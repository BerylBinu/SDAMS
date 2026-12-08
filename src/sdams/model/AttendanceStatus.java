package sdams.model;

/**
 * Attendance result for one student in one class.
 * Stored in attendance.txt in uppercase (rule 6).
 */
public enum AttendanceStatus {
    PRESENT("Present"),
    ABSENT("Absent"),
    LATE("Late");

    private final String displayName;

    AttendanceStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * True if the student actually came to the class.
     * Late still counts as attended (used for reports, and the
     * Student's rating feature also accepts PRESENT or LATE).
     */
    public boolean isAttended() {
        return this == PRESENT || this == LATE;
    }

    /** Shown in JComboBoxes and JTables instead of PRESENT. */
    @Override
    public String toString() {
        return displayName;
    }
}