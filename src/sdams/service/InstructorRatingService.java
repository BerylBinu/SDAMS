/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sdams.service;
import sdams.model.InstructorRating;
import sdams.util.FileManager;
import java.util.ArrayList;
import java.util.Locale;
/**
 *
 * @author lanim
 */
public class InstructorRatingService {
    public ArrayList<InstructorRating> getRatingsByInstructor(
        String instructorId) {

    ArrayList<InstructorRating> results = new ArrayList<>();

    ArrayList<String> lines = FileManager.readLines("ratings.txt");

    for (String line : lines) {

        InstructorRating rating =
                InstructorRating.fromFileLine(line);

        if (rating != null
                && rating.getInstructorId().equalsIgnoreCase(instructorId)) {

            results.add(rating);
        }
    }

    return results;
}
    public ArrayList<InstructorRating> searchRatings(
        String instructorId, String keyword) {

    ArrayList<InstructorRating> results = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
        return results;
    }

        String query = keyword.trim().toLowerCase(Locale.ROOT);

    for (InstructorRating rating :
            getRatingsByInstructor(instructorId)) {

        if (rating.getRatingId().equalsIgnoreCase(keyword)
                    || rating.getStudentId().toLowerCase(Locale.ROOT).contains(query)
                || rating.getClassId().equalsIgnoreCase(keyword)
                    || rating.getComment().toLowerCase(Locale.ROOT).contains(query)
                || rating.getRatingDate().equalsIgnoreCase(keyword)
                || String.valueOf(rating.getScore()).equals(keyword)) {

            results.add(rating);
        }
    }

    return results;
}
    
}
