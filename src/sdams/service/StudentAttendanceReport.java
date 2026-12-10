package sdams.service;

import sdams.model.AttendanceDetail;

/** Attendance report with one row per student. */
public class StudentAttendanceReport extends AttendanceReport {

    @Override
    public String getTitle() {
        return "Attendance by Student";
    }

    @Override
    protected String getGroupId(AttendanceDetail record) {
        return record.getStudentId();
    }

    @Override
    protected String getGroupName(AttendanceDetail record) {
        return record.getStudentName();
    }
}