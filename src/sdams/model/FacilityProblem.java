package sdams.model;

public class FacilityProblem {

    public enum Status {
        OPEN, IN_PROGRESS, RESOLVED
    }

    private final String problemId;
    private final String instructorId;
    private final String title;
    private final String description;
    private final String location;
    private final String reportDate;
    private final Status status;
    private final String remarks;

    public FacilityProblem(String problemId, String instructorId, String title,
                           String description, String location, String reportDate,
                           Status status, String remarks) {
        this.problemId = problemId;
        this.instructorId = instructorId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.reportDate = reportDate;
        this.status = status;
        this.remarks = remarks;
    }

    public String getProblemId() {
        return problemId;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getReportDate() {
        return reportDate;
    }

    public Status getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }
}