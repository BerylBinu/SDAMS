/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author lanim
 */
package sdams.model;

public class InstructorRating {

    private String ratingId;
    private String studentId;
    private String instructorId;
    private String classId;
    private int score;
    private String comment;
    private String ratingDate;

    public InstructorRating(String ratingId, String studentId,
            String instructorId, String classId, int score,
            String comment, String ratingDate) {

        this.ratingId = ratingId;
        this.studentId = studentId;
        this.instructorId = instructorId;
        this.classId = classId;
        this.score = score;
        this.comment = comment;
        this.ratingDate = ratingDate;
    }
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
public String toFileLine() {
    return ratingId + "|"
            + studentId + "|"
            + instructorId + "|"
            + classId + "|"
            + score + "|"
            + comment + "|"
            + ratingDate;
}

public static InstructorRating fromFileLine(String line) {

    String[] f = line.split("\\|", -1);

    if (f.length != 7) {
        return null;
    }

    try {
        int score = Integer.parseInt(f[4]);

        if (score < 1 || score > 5) {
            return null;
        }

        return new InstructorRating(
                f[0], f[1], f[2], f[3],
                score, f[5], f[6]
        );

    } catch (IllegalArgumentException e) {
        return null;
    }
}
}