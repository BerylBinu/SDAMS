
package sdams.service;

import java.time.LocalDate;
import java.util.ArrayList;
import sdams.model.Student;
import sdams.model.Rating;
import sdams.util.FileManager;

public class RatingService {

    private static final String ATTENDANCE_FILE = "attendance.txt";
    private static final String CLASS_FILE = "classes.txt";

    private final Student student;
    private final BookingService bookingService;

    // Constructor
    public RatingService(Student student) {
        this.student = student;
        this.bookingService = new BookingService(student);
    }

    // Read all instructor ratings
    private ArrayList<Rating> getAllRatings() {

        ArrayList<Rating> ratings = new ArrayList<>();

        for (String line :
                FileManager.readLines(Rating.FILE_NAME)) {

            Rating rating = Rating.fromFileLine(line);

            if (rating != null) {
                ratings.add(rating);
            }
        }

        return ratings;
    }

    // View ratings submitted by the logged-in student
    public ArrayList<Rating> getMyRatings() {

        ArrayList<Rating> myRatings = new ArrayList<>();

        for (Rating rating : getAllRatings()) {

            if (rating.getStudentId().equals(student.getId())) {
                myRatings.add(rating);
            }
        }

        return myRatings;
    }

    // Check whether the student attended a class
    public boolean hasAttendedClass(String classId) {

        for (String line :
                FileManager.readLines(ATTENDANCE_FILE)) {

            String[] parts = line.split("\\|", -1);

            if (parts.length != 6) {
                continue;
            }

            boolean sameClass = parts[1].equals(classId);

            boolean sameStudent =
                    parts[2].equals(student.getId());

            boolean attended = parts[3].equals("PRESENT")
                    || parts[3].equals("LATE");

            if (sameClass && sameStudent && attended) {
                return true;
            }
        }

        return false;
    }

    // Check whether the student has already rated a class
    public boolean hasRatedClass(String classId) {

        for (Rating rating : getMyRatings()) {

            if (rating.getClassId().equals(classId)) {
                return true;
            }
        }

        return false;
    }

    // Retrieve attended classes that have not been rated
    public ArrayList<String[]> getEligibleClasses() {

        ArrayList<String[]> eligibleClasses =
                new ArrayList<>();

        for (String line :
                FileManager.readLines(CLASS_FILE)) {

            String[] parts = line.split("\\|", -1);

            if (parts.length != 10) {
                continue;
            }

            String classId = parts[0];

            if (!parts[9].equals("CANCELLED")
                    && hasAttendedClass(classId)
                    && !hasRatedClass(classId)) {

                eligibleClasses.add(parts);
            }
        }

        return eligibleClasses;
    }

    // Submit a new instructor rating
    public String submitRating(String classId,
                               int score,
                               String comment) {

        // Validate class selection
        if (classId == null || classId.trim().isEmpty()) {
            return "Please select a class.";
        }

        // Validate rating score
        if (score < 1 || score > 5) {
            return "Rating must be between 1 and 5.";
        }

        // Validate comment
        if (comment == null) {
            comment = "";
        }

        if (comment.contains("|")
                || comment.contains("\n")
                || comment.contains("\r")) {

            return "Comment cannot contain pipes or line breaks.";
        }

        comment = comment.trim();

        // Find the instructor's class
        String[] classData =
                bookingService.findClass(classId);

        if (classData == null) {
            return "Class not found.";
        }

        if (classData[9].equals("CANCELLED")) {
            return "Cancelled classes cannot be rated.";
        }

        // Check attendance
        if (!hasAttendedClass(classId)) {
            return "You must attend this class before rating.";
        }

        // Prevent duplicate ratings
        if (hasRatedClass(classId)) {
            return "You have already rated this class.";
        }

        // Retrieve instructor ID
        String instructorId = classData[3];

        if (instructorId.trim().isEmpty()) {
            return "Instructor information is missing.";
        }

        // Generate rating ID
        String ratingId = FileManager.generateId(
                Rating.FILE_NAME, Rating.ID_PREFIX);

        // Create rating object
        Rating rating = new Rating(
                ratingId,
                student.getId(),
                instructorId,
                classId,
                score,
                comment,
                LocalDate.now().toString()
        );

        // Save rating to text file
        FileManager.appendLine(
                Rating.FILE_NAME, rating.toFileLine());

        // Verify that the rating was saved
        if (!FileManager.readLines(Rating.FILE_NAME)
                .contains(rating.toFileLine())) {

            return "Unable to verify that rating was saved.";
        }

        return "Rating submitted successfully!";
    }
}
