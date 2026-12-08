package sdams;

import java.util.ArrayList;
import sdams.model.Attendance;
import sdams.model.AttendanceStatus;
import sdams.util.FileManager;

/** Temporary test for Attendance Step A2 (Attendance model). Read-only: no file is changed. */
public class AttendanceA2Test {

    public static void main(String[] args) {
        System.out.println("--- Every line of attendance.txt -> object -> line again ---");
        ArrayList<String> lines = FileManager.readLines(Attendance.FILE_NAME);
        int attended = 0;

        for (String line : lines) {
            Attendance a = Attendance.fromFileLine(line);
            boolean same = a.toFileLine().equals(line);   // proves our format matches the file exactly
            System.out.println("  " + a + "   same line back? " + same);
            if (a.getStatus().isAttended()) {
                attended++;
            }
        }
        System.out.println("  " + attended + " of " + lines.size() + " records count as attended");

        System.out.println("\n--- Broken lines (all should be null) ---");
        System.out.println("  5 fields      : " + Attendance.fromFileLine("AT0099|C0001|S0001|PRESENT|T0001"));
        System.out.println("  7 fields      : " + Attendance.fromFileLine("AT0099|C0001|S0001|PRESENT|T0001|2026-11-02|x"));
        System.out.println("  bad status    : " + Attendance.fromFileLine("AT0099|C0001|S0001|HERE|T0001|2026-11-02"));
        System.out.println("  lowercase     : " + Attendance.fromFileLine("AT0099|C0001|S0001|present|T0001|2026-11-02"));

        System.out.println("\n--- Correction: ABSENT -> LATE ---");
        Attendance a = Attendance.fromFileLine("AT0005|C0004|S0001|ABSENT|T0001|2026-11-20");
        System.out.println("  before: " + a.toFileLine() + "   attended? " + a.getStatus().isAttended());
        a.correct(AttendanceStatus.LATE, "T0001", "2026-12-08");
        System.out.println("  after : " + a.toFileLine() + "   attended? " + a.getStatus().isAttended());

        System.out.println("\n--- Next ID ---");
        System.out.println("  " + FileManager.generateId(Attendance.FILE_NAME, Attendance.ID_PREFIX));
    }
}