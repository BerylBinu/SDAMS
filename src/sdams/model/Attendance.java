package sdams.model;

/**
 * One attendance record: one student in one class. One line of attendance.txt:
 *
 *   attendanceId|classId|studentId|status|recordedBy|recordDate
 *   AT0001|C0001|S0001|PRESENT|T0001|2026-11-02
 *
 * Written by the Attendance Officer.
 * Read by the Student's rating feature (only PRESENT or LATE may rate a class).
 */
public class Attendance {

    public static final String FILE_NAME = "attendance.txt";
    public static final String ID_PREFIX = "AT";

    private String attendanceId;
    private String classId;
    private String studentId;
    private AttendanceStatus status;
    private String recordedBy;      // ID of the Attendance Officer, e.g. T0001
    private String recordDate;      // yyyy-MM-dd (rule 3)

    public Attendance(String attendanceId, String classId, String studentId,
                      AttendanceStatus status, String recordedBy, String recordDate) {
        this.attendanceId = attendanceId;
        this.classId = classId;
        this.studentId = studentId;
        this.status = status;
        this.recordedBy = recordedBy;
        this.recordDate = recordDate;
    }

    /** Converts this record into one line of attendance.txt (exactly 6 fields). */
    public String toFileLine() {
        return attendanceId + "|" + classId + "|" + studentId + "|"
                + status.name() + "|" + recordedBy + "|" + recordDate;
    }

    /**
     * Turns one line of attendance.txt into an Attendance object.
     * Returns null if the line is broken (not 6 fields, or an unknown status).
     */
    public static Attendance fromFileLine(String line) {
        String[] f = line.split("\\|", -1);   // -1 keeps empty fields, so the count is exact
        if (f.length != 6) {
            return null;
        }

        try {
            AttendanceStatus status = AttendanceStatus.valueOf(f[3]);   // "LATE" -> LATE
            return new Attendance(f[0], f[1], f[2], status, f[4], f[5]);
        } catch (IllegalArgumentException e) {
            return null;   // unknown status such as "HERE"
        }
    }

    // ---------- getters ----------
    // No setters for ID, class or student: a record always belongs to the same student and class.

    public String getAttendanceId() { return attendanceId; }
    public String getClassId() { return classId; }
    public String getStudentId() { return studentId; }
    public AttendanceStatus getStatus() { return status; }
    public String getRecordedBy() { return recordedBy; }
    public String getRecordDate() { return recordDate; }

    // ---------- setters: only what a correction changes ----------

    /** Changes the result and who recorded it, and when (used when correcting a mistake). */
    public void correct(AttendanceStatus newStatus, String officerId, String date) {
        this.status = newStatus;
        this.recordedBy = officerId;
        this.recordDate = date;
    }

    @Override
    public String toString() {
        return attendanceId + " - " + studentId + " in " + classId + ": " + status
                + " (by " + recordedBy + " on " + recordDate + ")";
    }
}