
package sdams.model;

public class Booking {

    // Attributes
    private String bookingId;
    private String studentId;
    private String classId;
    private String bookingDate;
    private String status;

    // Constructor
    public Booking(String bookingId, String studentId,
                   String classId, String bookingDate,
                   String status) {

        this.bookingId = bookingId;
        this.studentId = studentId;
        this.classId = classId;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    // Getters
    public String getBookingId() {
        return bookingId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getClassId() {
        return classId;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Convert booking object into text file format
    public String toFileLine() {
        return bookingId + "|" + studentId + "|" + classId
                + "|" + bookingDate + "|" + status;
    }

    // Convert text file record into a Booking object
    public static Booking fromFileLine(String line) {

        String[] parts = line.split("\\|", -1);

        if (parts.length != 5) {
            throw new IllegalArgumentException("Invalid booking record.");
        }

        return new Booking(
                parts[0],
                parts[1],
                parts[2],
                parts[3],
                parts[4]
        );
    }
}
