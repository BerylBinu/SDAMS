package sdams.model;

/**
 * Attendance totals for one group in a report: one student, or one class.
 * Counts how many records were Present, Absent and Late.
 */
public class AttendanceSummary {

    private final String id;     // student ID or class ID
    private final String name;   // student name or class name
    private int presentCount;
    private int absentCount;
    private int lateCount;

    public AttendanceSummary(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /** Counts one more record with this status. */
    public void add(AttendanceStatus status) {
        switch (status) {
            case PRESENT:
                presentCount++;
                break;
            case ABSENT:
                absentCount++;
                break;
            case LATE:
                lateCount++;
                break;
        }
    }

    /** Adds another summary's counts to this one (used for the overall total). */
    public void addAll(AttendanceSummary other) {
        presentCount += other.presentCount;
        absentCount += other.absentCount;
        lateCount += other.lateCount;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getPresentCount() { return presentCount; }
    public int getAbsentCount() { return absentCount; }
    public int getLateCount() { return lateCount; }

    /** All records counted. */
    public int getTotal() {
        return presentCount + absentCount + lateCount;
    }

    /** Present + Late, because late students still attended. */
    public int getAttendedCount() {
        return presentCount + lateCount;
    }

    /** Attended / total as a percentage, e.g. 75.0. Zero if there are no records. */
    public double getAttendanceRate() {
        if (getTotal() == 0) {
            return 0;
        }
        return getAttendedCount() * 100.0 / getTotal();
    }

    @Override
    public String toString() {
        return String.format("%s %-28s total %d | present %d, absent %d, late %d | rate %.1f%%",
                id, name, getTotal(), presentCount, absentCount, lateCount, getAttendanceRate());
    }
}