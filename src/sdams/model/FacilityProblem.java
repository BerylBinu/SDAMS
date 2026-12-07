package sdams.model;

public class FacilityProblem {

    public static final String FILE_NAME = "problems.txt";
    public static final String ID_PREFIX = "FP";

    private String problemId;
    private String instructorId;
    private String title;
    private String description;
    private String location;
    private String reportDate;
    private ProblemStatus status;
    private String remarks;

    public FacilityProblem(String problemId, String instructorId,
            String title, String description, String location,
            String reportDate, ProblemStatus status, String remarks) {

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

    public ProblemStatus getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setStatus(ProblemStatus status) {
        this.status = status;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String toFileLine() {
        return problemId + "|" + instructorId + "|" + title + "|"
                + description + "|" + location + "|" + reportDate
                + "|" + status.name() + "|" + remarks;
    }

    public static FacilityProblem fromFileLine(String line) {

        String[] f = line.split("\\|", -1);

        if (f.length != 8) {
            return null;
        }

        try {
            return new FacilityProblem(
                    f[0], f[1], f[2], f[3],
                    f[4], f[5], ProblemStatus.valueOf(f[6]), f[7]
            );
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}