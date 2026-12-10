package sdams.service;

import java.util.ArrayList;
import sdams.model.AttendanceDetail;
import sdams.model.AttendanceSummary;

/**
 * Attendance Officer feature: Attendance Report.
 * Groups attendance records and counts Present, Absent and Late for each group.
 *
 * Abstract: this class knows HOW to build a report, but not WHAT to group by.
 * Each subclass answers that:
 *   StudentAttendanceReport - one row per student
 *   ClassAttendanceReport   - one row per class
 */
public abstract class AttendanceReport {

    // Reuse the joined records from the Attendance Records feature
    protected final AttendanceRecordService recordService = new AttendanceRecordService();

    /** Title shown above the report, e.g. "Attendance by Student". */
    public abstract String getTitle();

    /** Which group this record belongs to (a student ID or a class ID). */
    protected abstract String getGroupId(AttendanceDetail record);

    /** The name shown for that group (a student name or a class name). */
    protected abstract String getGroupName(AttendanceDetail record);

    /**
     * Builds the report: one AttendanceSummary per group.
     * The same steps work for any report; only the grouping differs.
     */
    public ArrayList<AttendanceSummary> generate() {
        ArrayList<AttendanceSummary> rows = new ArrayList<>();

        for (AttendanceDetail record : recordService.getAllDetails()) {
            // Calls the subclass's version: polymorphism
            String groupId = getGroupId(record);

            AttendanceSummary row = findRow(rows, groupId);
            if (row == null) {
                row = new AttendanceSummary(groupId, getGroupName(record));
                rows.add(row);
            }
            row.add(record.getStatus());
        }
        return rows;
    }

    /** Adds up every row into one overall summary for the bottom of the screen. */
    public AttendanceSummary getOverall(ArrayList<AttendanceSummary> rows) {
        AttendanceSummary overall = new AttendanceSummary("ALL", "Overall");
        for (AttendanceSummary r : rows) {
            overall.addAll(r);
        }
        return overall;
    }

    private AttendanceSummary findRow(ArrayList<AttendanceSummary> rows, String groupId) {
        for (AttendanceSummary r : rows) {
            if (r.getId().equals(groupId)) {
                return r;
            }
        }
        return null;
    }
}