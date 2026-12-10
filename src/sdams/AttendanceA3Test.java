package sdams;

import java.util.ArrayList;
import sdams.model.Attendance;
import sdams.model.AttendanceOfficer;
import sdams.model.AttendanceStatus;
import sdams.model.ClassSchedule;
import sdams.model.Student;
import sdams.service.AttendanceService;
import sdams.service.StaffService;
import sdams.util.FileManager;

/**
 * Temporary test for Attendance Step A3 (AttendanceService).
 * It changes attendance.txt and bookings.txt during the test,
 * then writes the original lines back at the end.
 */
public class AttendanceA3Test {

    public static void main(String[] args) {
        // Keep a copy of both files so we can put them back
        ArrayList<String> originalAttendance = FileManager.readLines(Attendance.FILE_NAME);
        ArrayList<String> originalBookings = FileManager.readLines("bookings.txt");

        // Log in as the demo Attendance Officer (T0001 Nur Aisyah)
        AttendanceOfficer officer = (AttendanceOfficer) new StaffService().findById("T0001");
        AttendanceService service = new AttendanceService(officer);

        System.out.println("--- Classes ready for attendance (finished, not cancelled) ---");
        for (ClassSchedule c : service.getClassesForAttendance()) {
            System.out.println("  " + c.getClassId() + " " + c.getClassName() + " on " + c.getDate());
        }

        System.out.println("\n--- Students booked into C0001 ---");
        for (Student s : service.getBookedStudents("C0001")) {
            Attendance a = service.findRecord("C0001", s.getId());
            System.out.println("  " + s.getId() + " " + s.getName() + " -> "
                    + (a == null ? "not taken yet" : a.getStatus()));
        }

        System.out.println("\n--- Errors ---");
        System.out.println("  no status      : " + service.saveAttendance("C0001", "S0001", null));
        System.out.println("  unknown class  : " + service.saveAttendance("C9999", "S0001", AttendanceStatus.PRESENT));
        System.out.println("  cancelled class: " + service.saveAttendance("C0003", "S0001", AttendanceStatus.PRESENT));
        System.out.println("  future class   : " + service.saveAttendance("C0006", "S0002", AttendanceStatus.PRESENT));
        System.out.println("  not booked     : " + service.saveAttendance("C0001", "S0003", AttendanceStatus.PRESENT));

        System.out.println("\n--- Correction: John in C0004, ABSENT -> LATE ---");
        System.out.println("  Result: " + service.saveAttendance("C0004", "S0001", AttendanceStatus.LATE));
        System.out.println("  Now   : " + service.findRecord("C0004", "S0001").toFileLine());
        System.out.println("  Records in file: " + service.getAllRecords().size() + " (still 7, no duplicate)");

        System.out.println("\n--- New record: book Kevin (S0003) into C0005, then mark PRESENT ---");
        FileManager.appendLine("bookings.txt", "B9999|S0003|C0005|2026-12-01|BOOKED");
        System.out.println("  Before: " + service.findRecord("C0005", "S0003"));
        System.out.println("  Result: " + service.saveAttendance("C0005", "S0003", AttendanceStatus.PRESENT));
        System.out.println("  After : " + service.findRecord("C0005", "S0003").toFileLine());
        System.out.println("  Records in file: " + service.getAllRecords().size());

        // Put both files back exactly as they were
        FileManager.writeLines(Attendance.FILE_NAME, originalAttendance);
        FileManager.writeLines("bookings.txt", originalBookings);
        System.out.println("\n--- Files restored: " + service.getAllRecords().size() + " records, John in C0004 is "
                + service.findRecord("C0004", "S0001").getStatus() + " again ---");
    }
}