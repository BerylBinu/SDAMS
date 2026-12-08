package sdams.service;

import java.time.LocalDate;
import java.util.ArrayList;
import sdams.model.Attendance;
import sdams.model.AttendanceDetail;
import sdams.model.AttendanceStatus;
import sdams.model.ClassSchedule;
import sdams.model.User;
import sdams.util.FileManager;
import sdams.util.Validator;

/**
 * Attendance Officer feature: Attendance Records.
 * View and search attendance by student, class, instructor, discipline and date.
 * Read-only. Joins attendance.txt with classes.txt and users.txt by ID.
 */
public class AttendanceRecordService {

    private final ClassScheduleService classService = new ClassScheduleService();
    private final UserService userService = new UserService();

    // ===================== VIEW =====================

    /** Every attendance record, joined with its class, student and instructor. */
    public ArrayList<AttendanceDetail> getAllDetails() {
        // Read each file once, then match by ID
        ArrayList<ClassSchedule> classes = classService.getAllClasses();
        ArrayList<User> users = userService.getAllUsers();

        ArrayList<AttendanceDetail> details = new ArrayList<>();

        for (String line : FileManager.readLines(Attendance.FILE_NAME)) {
            Attendance a = Attendance.fromFileLine(line);
            if (a == null) {
                continue;   // skip broken lines
            }

            ClassSchedule cls = findClass(classes, a.getClassId());
            String studentName = findUserName(users, a.getStudentId());
            String instructorName = "(unknown)";
            if (cls != null) {
                instructorName = findUserName(users, cls.getInstructorId());
            }

            details.add(new AttendanceDetail(a, cls, studentName, instructorName));
        }
        return details;
    }

    /** Every discipline used by a class, once each, for a drop-down. */
    public ArrayList<String> getDisciplines() {
        ArrayList<String> disciplines = new ArrayList<>();
        for (ClassSchedule c : classService.getAllClasses()) {
            if (!disciplines.contains(c.getDiscipline())) {
                disciplines.add(c.getDiscipline());
            }
        }
        return disciplines;
    }

    // ===================== SEARCH =====================

    /**
     * Checks the date boxes before searching.
     * Empty dates are allowed (no limit). Returns an error message, or null if OK.
     */
    public String validateFilter(String fromDate, String toDate) {
        if (!Validator.isEmpty(fromDate) && !Validator.isValidDate(fromDate.trim())) {
            return "From date must be a real date in yyyy-MM-dd format, e.g. 2026-11-01";
        }
        if (!Validator.isEmpty(toDate) && !Validator.isValidDate(toDate.trim())) {
            return "To date must be a real date in yyyy-MM-dd format, e.g. 2026-11-30";
        }
        if (!Validator.isEmpty(fromDate) && !Validator.isEmpty(toDate)
                && LocalDate.parse(fromDate.trim()).isAfter(LocalDate.parse(toDate.trim()))) {
            return "From date cannot be after To date.";
        }
        return null;
    }

    /**
     * Returns the records that match ALL the filters given.
     * Leave a filter empty (or null) to ignore it:
     *   student    - student ID or name contains this
     *   classText  - class ID or class name contains this
     *   instructor - instructor ID or name contains this
     *   discipline - exact discipline, e.g. "Karate"
     *   fromDate / toDate - class date range, yyyy-MM-dd, both inclusive
     *   status     - PRESENT, ABSENT or LATE
     * Call validateFilter first so the dates are known to be valid.
     */
    public ArrayList<AttendanceDetail> searchRecords(String student, String classText,
            String instructor, String discipline, String fromDate, String toDate,
            AttendanceStatus status) {

        ArrayList<AttendanceDetail> results = new ArrayList<>();

        for (AttendanceDetail d : getAllDetails()) {
            if (!matches(student, d.getStudentId(), d.getStudentName())) {
                continue;
            }
            if (!matches(classText, d.getClassId(), d.getClassName())) {
                continue;
            }
            if (!matches(instructor, d.getInstructorId(), d.getInstructorName())) {
                continue;
            }
            if (!Validator.isEmpty(discipline) && !d.getDiscipline().equalsIgnoreCase(discipline.trim())) {
                continue;
            }
            if (!isInDateRange(d.getClassDate(), fromDate, toDate)) {
                continue;
            }
            if (status != null && d.getStatus() != status) {
                continue;
            }
            results.add(d);   // passed every filter
        }
        return results;
    }

    // ===================== HELPERS =====================

    /** True if the keyword is empty, or found in the ID or the name (not case-sensitive). */
    private boolean matches(String keyword, String id, String name) {
        if (Validator.isEmpty(keyword)) {
            return true;
        }
        String k = keyword.trim().toLowerCase();
        return id.toLowerCase().contains(k) || name.toLowerCase().contains(k);
    }

    /** True if the date is between from and to (inclusive). An empty limit means no limit. */
    private boolean isInDateRange(String date, String fromDate, String toDate) {
        boolean noFilter = Validator.isEmpty(fromDate) && Validator.isEmpty(toDate);
        if (noFilter) {
            return true;
        }
        if (!Validator.isValidDate(date)) {
            return false;   // a record whose class has no valid date can't be placed in a range
        }
        LocalDate d = LocalDate.parse(date);
        if (!Validator.isEmpty(fromDate) && d.isBefore(LocalDate.parse(fromDate.trim()))) {
            return false;
        }
        if (!Validator.isEmpty(toDate) && d.isAfter(LocalDate.parse(toDate.trim()))) {
            return false;
        }
        return true;
    }

    private ClassSchedule findClass(ArrayList<ClassSchedule> classes, String classId) {
        for (ClassSchedule c : classes) {
            if (c.getClassId().equals(classId)) {
                return c;
            }
        }
        return null;
    }

    private String findUserName(ArrayList<User> users, String userId) {
        for (User u : users) {
            if (u.getId().equals(userId)) {
                return u.getName();
            }
        }
        return "(unknown)";
    }
}