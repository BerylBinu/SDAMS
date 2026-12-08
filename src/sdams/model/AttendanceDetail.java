package sdams.model;

/**
 * One attendance record joined with the class, student and instructor it refers to,
 * ready to show in a table or search on.
 *
 * attendance.txt only stores IDs (rule 4: link by ID). This class HAS an
 * Attendance and adds the names and class details looked up from the
 * other files, so the screen never has to read them itself.
 */
public class AttendanceDetail {

    private final Attendance attendance;
    private final String studentName;
    private final String className;
    private final String discipline;
    private final String classDate;
    private final String instructorId;
    private final String instructorName;

    /**
     * cls can be null if the class no longer exists; the class fields then show a note.
     */
    public AttendanceDetail(Attendance attendance, ClassSchedule cls,
                            String studentName, String instructorName) {
        this.attendance = attendance;
        this.studentName = studentName;
        this.instructorName = instructorName;

        if (cls != null) {
            this.className = cls.getClassName();
            this.discipline = cls.getDiscipline();
            this.classDate = cls.getDate();
            this.instructorId = cls.getInstructorId();
        } else {
            this.className = "(unknown class)";
            this.discipline = "";
            this.classDate = "";
            this.instructorId = "";
        }
    }

    // The record itself and shortcuts to its fields
    public Attendance getAttendance() { return attendance; }
    public String getAttendanceId() { return attendance.getAttendanceId(); }
    public String getClassId() { return attendance.getClassId(); }
    public String getStudentId() { return attendance.getStudentId(); }
    public AttendanceStatus getStatus() { return attendance.getStatus(); }
    public String getRecordedBy() { return attendance.getRecordedBy(); }

    // Joined details
    public String getStudentName() { return studentName; }
    public String getClassName() { return className; }
    public String getDiscipline() { return discipline; }
    public String getClassDate() { return classDate; }
    public String getInstructorId() { return instructorId; }
    public String getInstructorName() { return instructorName; }

    @Override
    public String toString() {
        return getAttendanceId() + " | " + classDate + " | " + getClassId() + " " + className
                + " (" + discipline + ", " + instructorName + ") | "
                + getStudentId() + " " + studentName + " | " + getStatus();
    }
}