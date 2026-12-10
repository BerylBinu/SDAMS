package sdams;

import java.util.ArrayList;
import sdams.model.AttendanceSummary;
import sdams.service.AttendanceReport;
import sdams.service.ClassAttendanceReport;
import sdams.service.StudentAttendanceReport;

/** Temporary test for Attendance Step A5 (attendance reports). Read-only: no file is changed. */
public class AttendanceA5Test {

    public static void main(String[] args) {
        // One array of the PARENT type holding both kinds of report
        AttendanceReport[] reports = {
            new StudentAttendanceReport(),
            new ClassAttendanceReport()
        };

        // The same loop and the same method calls give different reports = polymorphism
        for (AttendanceReport report : reports) {
            System.out.println("--- " + report.getTitle() + " ---");

            ArrayList<AttendanceSummary> rows = report.generate();
            for (AttendanceSummary row : rows) {
                System.out.println("  " + row);
            }
            System.out.println("  " + report.getOverall(rows));
            System.out.println();
        }
    }
}