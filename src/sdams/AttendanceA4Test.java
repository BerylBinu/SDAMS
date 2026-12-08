package sdams;

import java.util.ArrayList;
import sdams.model.AttendanceDetail;
import sdams.model.AttendanceStatus;
import sdams.service.AttendanceRecordService;

/** Temporary test for Attendance Step A4 (attendance records search). Read-only: no file is changed. */
public class AttendanceA4Test {

    public static void main(String[] args) {
        AttendanceRecordService service = new AttendanceRecordService();

        System.out.println("--- All records, joined with class, student and instructor ---");
        printList(service.getAllDetails());

        System.out.println("\n--- Disciplines for the drop-down ---");
        System.out.println("  " + service.getDisciplines());

        System.out.println("\n--- Student 'aisha' ---");
        printList(service.searchRecords("aisha", "", "", "", "", "", null));

        System.out.println("\n--- Instructor 'raj' ---");
        printList(service.searchRecords("", "", "raj", "", "", "", null));

        System.out.println("\n--- Discipline 'Judo' ---");
        printList(service.searchRecords("", "", "", "Judo", "", "", null));

        System.out.println("\n--- Classes from 2026-11-01 to 2026-11-15 ---");
        printList(service.searchRecords("", "", "", "", "2026-11-01", "2026-11-15", null));

        System.out.println("\n--- John + Karate + Present ---");
        printList(service.searchRecords("john", "", "", "Karate", "", "", AttendanceStatus.PRESENT));

        System.out.println("\n--- Class 'kata' ---");
        printList(service.searchRecords("", "kata", "", "", "", "", null));

        System.out.println("\n--- Only ABSENT ---");
        printList(service.searchRecords("", "", "", "", "", "", AttendanceStatus.ABSENT));

        System.out.println("\n--- Bad filters ---");
        System.out.println("  " + service.validateFilter("2026-11-31", ""));
        System.out.println("  " + service.validateFilter("2026-12-01", "2026-11-01"));
        System.out.println("  Good: " + service.validateFilter("2026-11-01", "2026-11-30"));
    }

    private static void printList(ArrayList<AttendanceDetail> list) {
        if (list.isEmpty()) {
            System.out.println("  (no records)");
        }
        for (AttendanceDetail d : list) {
            System.out.println("  " + d);
        }
        System.out.println("  -> " + list.size() + " record(s)");
    }
}