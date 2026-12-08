/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author lanim
 */

package sdams.model;
import java.util.Locale;

public class ClassSchedule {

    // File information
    public static final String FILE_NAME = "classes.txt";
    public static final String ID_PREFIX = "C";

    // Attributes
    private final String classId;
    private String className;
    private String discipline;
    private final String instructorId;
    private String date;
    private String startTime;
    private String endTime;
    private int capacity;
    private double fee;
    private ClassStatus status;

    // Constructor
    public ClassSchedule(String classId, String className,
            String discipline, String instructorId,
            String date, String startTime, String endTime,
            int capacity, double fee, ClassStatus status) {

        this.classId = classId;
        this.className = className;
        this.discipline = discipline;
        this.instructorId = instructorId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.capacity = capacity;
        this.fee = fee;
        this.status = status;
    }

    // Getters
    public String getClassId() {
        return classId;
    }

    public String getClassName() {
        return className;
    }

    public String getDiscipline() {
        return discipline;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public String getDate() {
        return date;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getFee() {
        return fee;
    }

    public ClassStatus getStatus() {
        return status;
    }

    // Setters for editable information
    public void setClassName(String className) {
        this.className = className;
    }

    public void setDiscipline(String discipline) {
        this.discipline = discipline;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public void setStatus(ClassStatus status) {
        this.status = status;
    }
    // Convert ClassSchedule object into a text file record
public String toFileLine() {

    return classId + "|" +
           className + "|" +
           discipline + "|" +
           instructorId + "|" +
           date + "|" +
           startTime + "|" +
           endTime + "|" +
           capacity + "|" +
           String.format(Locale.US, "%.2f", fee) + "|" +
           status.name();
}


// Convert a text file record into a ClassSchedule object
public static ClassSchedule fromFileLine(String line) {

    String[] f = line.split("\\|", -1);

    if (f.length != 10) {
        return null;
    }

    try {

        String classId = f[0];
        String className = f[1];
        String discipline = f[2];
        String instructorId = f[3];
        String date = f[4];
        String startTime = f[5];
        String endTime = f[6];

        int capacity = Integer.parseInt(f[7]);
        double fee = Double.parseDouble(f[8]);

        ClassStatus status = ClassStatus.valueOf(f[9]);

        return new ClassSchedule(
            classId,
            className,
            discipline,
            instructorId,
            date,
            startTime,
            endTime,
            capacity,
            fee,
            status
        );

    } catch (IllegalArgumentException e) {
        return null;
    }
}

}