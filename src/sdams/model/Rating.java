
package sdams.model;

public class Rating {

    // File information
    public static final String FILE_NAME = "ratings.txt";
    public static final String ID_PREFIX = "R";

    // Attributes
    private String ratingId;
    private String studentId;
    private String instructorId;
    private String classId;
    private int score;
    private String comment;
    private String ratingDate;

    // Constructor
    public Rating(String ratingId, String studentId,
                  String instructorId, String classId,
                  int score, String comment,
                  String ratingDate) {

        if (score < 1 || score > 5) {
            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5.");
        }

        if (comment == null || comment.contains("|")
                || comment.contains("\n")
                || comment.contains("\r")) {
            throw new IllegalArgumentException(
                    "Invalid rating comment.");
        }

        this.ratingId = ratingId;
        this.studentId = studentId;
        this.instructorId = instructorId;
        this.classId = classId;
        this.score = score;
        this.comment = comment;
        this.ratingDate = ratingDate;
    }

    // Getters
    public String getRatingId() {
        return ratingId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public String getClassId() {
        return classId;
    }

    public int getScore() {
        return score;
    }

    public String getComment() {
        return comment;
    }

    public String getRatingDate() {
        return ratingDate;
    }

    // Convert object into text file format
    public String toFileLine() {
        return ratingId + "|" + studentId + "|"
                + instructorId + "|" + classId + "|"
                + score + "|" + comment + "|"
                + ratingDate;
    }

    // Convert text file record into a Rating object
    public static Rating fromFileLine(String line) {

        String[] parts = line.split("\\|", -1);

        if (parts.length != 7) {
            return null;
        }

        try {
            return new Rating(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    Integer.parseInt(parts[4]),
                    parts[5],
                    parts[6]
            );
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
