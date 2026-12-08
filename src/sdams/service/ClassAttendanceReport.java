package sdams.service;

import sdams.model.AttendanceDetail;

/** Attendance report with one row per class. */
public class ClassAttendanceReport extends AttendanceReport {

    @Override
    public String getTitle() {
        return "Attendance by Class";
    }

    @Override
    protected String getGroupId(AttendanceDetail record) {
        return record.getClassId();
    }

    @Override
    protected String getGroupName(AttendanceDetail record) {
        return record.getClassName() + " (" + record.getClassDate() + ")";
    }
}