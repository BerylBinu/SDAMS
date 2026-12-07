package sdams.service;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Locale;
import sdams.model.ClassSchedule;
import sdams.model.ClassStatus;
import sdams.util.FileManager;
import sdams.util.Validator;

/** Text-file operations for class schedules. Instructor screens use scoped methods. */
public class ClassScheduleService {

    public boolean createClass(String className, String discipline,
            String instructorId, String date, String startTime,
            String endTime, int capacity, double fee) {
        if (Validator.isEmpty(className) || Validator.isEmpty(discipline)
                || Validator.isEmpty(instructorId) || Validator.isEmpty(date)
                || !validTime(startTime) || !validTime(endTime)
                || Validator.containsDelimiter(className)
                || Validator.containsDelimiter(discipline)
                || Validator.containsDelimiter(instructorId)
                || !Validator.isValidDate(date) || capacity <= 0 || !Double.isFinite(fee) || fee < 0
                || !after(startTime, endTime)) {
            return false;
        }
        String id = FileManager.generateId(ClassSchedule.FILE_NAME, ClassSchedule.ID_PREFIX);
        ClassSchedule record = new ClassSchedule(id, className.trim(), discipline.trim(),
                instructorId, date, startTime, endTime, capacity, fee, ClassStatus.OPEN);
        FileManager.appendLine(ClassSchedule.FILE_NAME, record.toFileLine());
        return true;
    }

    public ArrayList<ClassSchedule> getAllClasses() {
        ArrayList<ClassSchedule> results = new ArrayList<>();
        for (String line : FileManager.readLines(ClassSchedule.FILE_NAME)) {
            ClassSchedule record = ClassSchedule.fromFileLine(line);
            if (record != null) results.add(record);
        }
        return results;
    }

    public ArrayList<ClassSchedule> getClassesByInstructor(String instructorId) {
        ArrayList<ClassSchedule> results = new ArrayList<>();
        if (Validator.isEmpty(instructorId)) return results;
        for (ClassSchedule record : getAllClasses()) {
            if (record.getInstructorId().equalsIgnoreCase(instructorId)) results.add(record);
        }
        return results;
    }

    public ArrayList<ClassSchedule> searchClasses(String keyword) {
        return search(getAllClasses(), keyword);
    }

    public ArrayList<ClassSchedule> searchClasses(String instructorId, String keyword) {
        return search(getClassesByInstructor(instructorId), keyword);
    }

    private ArrayList<ClassSchedule> search(ArrayList<ClassSchedule> source, String keyword) {
        ArrayList<ClassSchedule> results = new ArrayList<>();
        if (Validator.isEmpty(keyword)) return results;
        String query = keyword.trim().toLowerCase(Locale.ROOT);
        for (ClassSchedule c : source) {
            if (c.getClassId().equalsIgnoreCase(query)
                    || c.getClassName().toLowerCase(Locale.ROOT).contains(query)
                    || c.getDiscipline().toLowerCase(Locale.ROOT).contains(query)
                    || c.getDate().equalsIgnoreCase(query)
                    || c.getStatus().name().equalsIgnoreCase(query)) results.add(c);
        }
        return results;
    }

    public boolean cancelClass(String classId) {
        return cancelClass(classId, null);
    }

    public boolean cancelClass(String classId, String instructorId) {
        return changeClass(classId, instructorId, null, true);
    }

    public boolean updateClass(ClassSchedule updatedClass) {
        return updateClass(updatedClass, null);
    }

    public boolean updateClass(ClassSchedule updatedClass, String instructorId) {
        if (updatedClass == null || Validator.isEmpty(updatedClass.getClassName())
                || Validator.isEmpty(updatedClass.getDiscipline())
                || Validator.containsDelimiter(updatedClass.getClassName())
                || Validator.containsDelimiter(updatedClass.getDiscipline())
                || !Validator.isValidDate(updatedClass.getDate())
                || !validTime(updatedClass.getStartTime()) || !validTime(updatedClass.getEndTime())
                || !after(updatedClass.getStartTime(), updatedClass.getEndTime())
                || updatedClass.getCapacity() <= 0 || !Double.isFinite(updatedClass.getFee())
                || updatedClass.getFee() < 0) return false;
        return changeClass(updatedClass.getClassId(), instructorId, updatedClass, false);
    }

    private boolean changeClass(String classId, String instructorId,
            ClassSchedule replacement, boolean cancel) {
        if (Validator.isEmpty(classId)) return false;
        ArrayList<String> lines = FileManager.readLines(ClassSchedule.FILE_NAME);
        ArrayList<String> updated = new ArrayList<>();
        boolean found = false;
        for (String line : lines) {
            ClassSchedule current = ClassSchedule.fromFileLine(line);
            boolean ownedMatch = current != null && current.getClassId().equalsIgnoreCase(classId)
                    && (instructorId == null || current.getInstructorId().equalsIgnoreCase(instructorId));
            if (ownedMatch) {
                if (cancel) current.setStatus(ClassStatus.CANCELLED);
                else {
                    current.setClassName(replacement.getClassName().trim());
                    current.setDiscipline(replacement.getDiscipline().trim());
                    current.setDate(replacement.getDate());
                    current.setStartTime(replacement.getStartTime());
                    current.setEndTime(replacement.getEndTime());
                    current.setCapacity(replacement.getCapacity());
                    current.setFee(replacement.getFee());
                }
                updated.add(current.toFileLine());
                found = true;
            } else updated.add(line);
        }
        if (found) FileManager.writeLines(ClassSchedule.FILE_NAME, updated);
        return found;
    }

    private boolean validTime(String value) {
        if (value == null || !value.matches("([01]\\d|2[0-3]):[0-5]\\d")) return false;
        try { LocalTime.parse(value); return true; }
        catch (DateTimeParseException ex) { return false; }
    }

    private boolean after(String start, String end) {
        try { return LocalTime.parse(end).isAfter(LocalTime.parse(start)); }
        catch (DateTimeParseException ex) { return false; }
    }
}
