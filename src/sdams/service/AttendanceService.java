package sdams.service;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import sdams.model.Attendance;
import sdams.model.AttendanceOfficer;
import sdams.model.AttendanceStatus;
import sdams.model.Booking;
import sdams.model.ClassSchedule;
import sdams.model.ClassStatus;
import sdams.model.Student;
import sdams.util.FileManager;

/**
 * Attendance Officer feature: Manage Class Attendance.
 * Lists the students booked into a finished class and records each one as
 * PRESENT, ABSENT or LATE. Recording again for the same student and class
 * corrects the existing record instead of adding a duplicate.
 */
public class AttendanceService {

    private static final String BOOKINGS_FILE = "bookings.txt";

    // The logged-in officer: their ID is saved as "recordedBy"
    private final AttendanceOfficer officer;

    // Reuse other members' services instead of reading their files by position
    private final ClassScheduleService classService = new ClassScheduleService();
    private final StudentAccountService studentService = new StudentAccountService();

    public AttendanceService(AttendanceOfficer officer) {
        this.officer = officer;
    }

    // ===================== CLASSES =====================

    /** Returns the class with this ID, or null if not found. */
    public ClassSchedule findClass(String classId) {
        for (ClassSchedule c : classService.getAllClasses()) {
            if (c.getClassId().equals(classId)) {
                return c;
            }
        }
        return null;
    }

    /** True if the class's date and end time are in the past. */
    public boolean hasClassEnded(ClassSchedule c) {
        try {
            LocalDateTime end = LocalDate.parse(c.getDate()).atTime(LocalTime.parse(c.getEndTime()));
            return end.isBefore(LocalDateTime.now());
        } catch (DateTimeException e) {
            return false;   // broken date or time: treat as not finished
        }
    }

    /** Classes attendance can be taken for: finished and not cancelled. */
    public ArrayList<ClassSchedule> getClassesForAttendance() {
        ArrayList<ClassSchedule> results = new ArrayList<>();
        for (ClassSchedule c : classService.getAllClasses()) {
            if (c.getStatus() != ClassStatus.CANCELLED && hasClassEnded(c)) {
                results.add(c);
            }
        }
        return results;
    }

    // ===================== STUDENTS IN A CLASS =====================

    /** Students with an active (BOOKED) booking for this class. */
    public ArrayList<Student> getBookedStudents(String classId) {
        ArrayList<Student> students = new ArrayList<>();

        for (String line : FileManager.readLines(BOOKINGS_FILE)) {
            Booking b;
            try {
                b = Booking.fromFileLine(line);
            } catch (IllegalArgumentException e) {
                continue;   // skip a broken booking line
            }

            if (b.getClassId().equals(classId) && b.getStatus().equals("BOOKED")) {
                Student s = studentService.findById(b.getStudentId());
                if (s != null) {   // skip bookings of students who no longer exist
                    students.add(s);
                }
            }
        }
        return students;
    }

    /** True if this student has an active booking for this class. */
    public boolean isStudentBooked(String classId, String studentId) {
        for (Student s : getBookedStudents(classId)) {
            if (s.getId().equals(studentId)) {
                return true;
            }
        }
        return false;
    }

    // ===================== ATTENDANCE RECORDS =====================

    /** Every record in attendance.txt. Broken lines are skipped. */
    public ArrayList<Attendance> getAllRecords() {
        ArrayList<Attendance> records = new ArrayList<>();
        for (String line : FileManager.readLines(Attendance.FILE_NAME)) {
            Attendance a = Attendance.fromFileLine(line);
            if (a != null) {
                records.add(a);
            }
        }
        return records;
    }

    /** The record for this student in this class, or null if not taken yet. */
    public Attendance findRecord(String classId, String studentId) {
        for (Attendance a : getAllRecords()) {
            if (a.getClassId().equals(classId) && a.getStudentId().equals(studentId)) {
                return a;
            }
        }
        return null;
    }

    // ===================== SAVE (ADD OR CORRECT) =====================

    /**
     * Records a student's attendance for a class.
     * If a record already exists it is corrected, so there is never more than
     * one record per student per class. Returns an error message, or null if it worked.
     */
    public String saveAttendance(String classId, String studentId, AttendanceStatus status) {
        if (status == null) {
            return "Please choose Present, Absent or Late.";
        }

        ClassSchedule c = findClass(classId);
        if (c == null) {
            return "Class " + classId + " not found.";
        }
        if (c.getStatus() == ClassStatus.CANCELLED) {
            return c.getClassName() + " was cancelled, so attendance cannot be taken.";
        }
        if (!hasClassEnded(c)) {
            return "Attendance can only be taken after the class ends ("
                    + c.getDate() + " " + c.getEndTime() + ").";
        }
        if (!isStudentBooked(classId, studentId)) {
            return "Student " + studentId + " is not booked into " + c.getClassName() + ".";
        }

        String today = LocalDate.now().toString();
        Attendance existing = findRecord(classId, studentId);

        if (existing == null) {
            // First time: add a new line
            String id = FileManager.generateId(Attendance.FILE_NAME, Attendance.ID_PREFIX);
            Attendance a = new Attendance(id, classId, studentId, status, officer.getId(), today);
            FileManager.appendLine(Attendance.FILE_NAME, a.toFileLine());
        } else {
            // Already taken: correct that same line (same ID)
            existing.correct(status, officer.getId(), today);

            ArrayList<String> lines = FileManager.readLines(Attendance.FILE_NAME);
            for (int i = 0; i < lines.size(); i++) {
                if (lines.get(i).startsWith(existing.getAttendanceId() + "|")) {
                    lines.set(i, existing.toFileLine());
                    break;
                }
            }
            FileManager.writeLines(Attendance.FILE_NAME, lines);
        }
        return null;
    }

    // ===================== HELPERS =====================

    /** Student's name for tables, or a note if the student no longer exists. */
    public String getStudentName(String studentId) {
        Student s = studentService.findById(studentId);
        if (s == null) {
            return "(unknown student)";
        }
        return s.getName();
    }
}