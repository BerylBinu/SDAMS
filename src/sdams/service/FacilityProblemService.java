
package sdams.service;

import sdams.model.FacilityProblem;
import sdams.model.ProblemStatus;
import sdams.util.FileManager;
import sdams.util.Validator;
import java.util.ArrayList;

public class FacilityProblemService {

    // Report a new facility problem
    public boolean reportProblem(String instructorId, String title,
            String description, String location, String reportDate) {

        if (Validator.isEmpty(instructorId)
                || Validator.isEmpty(title)
                || Validator.isEmpty(description)
                || Validator.isEmpty(location)
                || Validator.isEmpty(reportDate)) {
            return false;
        }

        if (Validator.containsDelimiter(instructorId)
                || Validator.containsDelimiter(title)
                || Validator.containsDelimiter(description)
                || Validator.containsDelimiter(location)) {
            return false;
        }

        if (!Validator.isValidDate(reportDate)) {
            return false;
        }

        String problemId = FileManager.generateId(
                FacilityProblem.FILE_NAME, FacilityProblem.ID_PREFIX);

        FacilityProblem problem = new FacilityProblem(
                problemId, instructorId, title, description,
                location, reportDate, ProblemStatus.OPEN, "");

        FileManager.appendLine(
                FacilityProblem.FILE_NAME, problem.toFileLine());

        return true;
    }

    // View problems belonging to an instructor
    public ArrayList<FacilityProblem> getProblemsByInstructor(
            String instructorId) {

        ArrayList<FacilityProblem> results = new ArrayList<>();
        ArrayList<String> lines =
                FileManager.readLines(FacilityProblem.FILE_NAME);

        for (String line : lines) {
            FacilityProblem problem =
                    FacilityProblem.fromFileLine(line);

            if (problem != null
                    && problem.getInstructorId().equalsIgnoreCase(instructorId)) {
                results.add(problem);
            }
        }

        return results;
    }

    // Search facility problems
    public ArrayList<FacilityProblem> searchProblems(
            String instructorId, String keyword) {

        ArrayList<FacilityProblem> results = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }

        for (FacilityProblem problem :
                getProblemsByInstructor(instructorId)) {

            if (problem.getProblemId().equalsIgnoreCase(keyword)
                    || problem.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || problem.getLocation().toLowerCase().contains(keyword.toLowerCase())
                    || problem.getStatus().name().equalsIgnoreCase(keyword)) {

                results.add(problem);
            }
        }

        return results;
    }

    // Update a facility problem
    public boolean updateProblem(FacilityProblem updatedProblem) {

        if (updatedProblem == null) {
            return false;
        }

        if (Validator.isEmpty(updatedProblem.getTitle())
                || Validator.isEmpty(updatedProblem.getDescription())
                || Validator.isEmpty(updatedProblem.getLocation())) {
            return false;
        }

        if (Validator.containsDelimiter(updatedProblem.getTitle())
                || Validator.containsDelimiter(updatedProblem.getDescription())
                || Validator.containsDelimiter(updatedProblem.getLocation())) {
            return false;
        }

        ArrayList<String> lines =
                FileManager.readLines(FacilityProblem.FILE_NAME);

        ArrayList<String> updatedLines = new ArrayList<>();
        boolean found = false;

        for (String line : lines) {
            FacilityProblem existing =
                    FacilityProblem.fromFileLine(line);

            if (existing != null
                    && existing.getProblemId().equalsIgnoreCase(
                            updatedProblem.getProblemId())
                    && existing.getInstructorId().equalsIgnoreCase(
                            updatedProblem.getInstructorId())) {

                existing.setTitle(updatedProblem.getTitle());
                existing.setDescription(updatedProblem.getDescription());
                existing.setLocation(updatedProblem.getLocation());

                updatedLines.add(existing.toFileLine());
                found = true;

            } else {
                updatedLines.add(line);
            }
        }

        if (found) {
            FileManager.writeLines(
                    FacilityProblem.FILE_NAME, updatedLines);
        }

        return found;
    }

    // Delete a facility problem
    public boolean deleteProblem(String problemId, String instructorId) {

        ArrayList<String> lines =
                FileManager.readLines(FacilityProblem.FILE_NAME);

        ArrayList<String> updatedLines = new ArrayList<>();
        boolean found = false;

        for (String line : lines) {
            FacilityProblem problem =
                    FacilityProblem.fromFileLine(line);

            if (problem != null
                    && problem.getProblemId().equalsIgnoreCase(problemId)
                    && problem.getInstructorId().equalsIgnoreCase(instructorId)) {

                found = true;

            } else {
                updatedLines.add(line);
            }
        }

        if (found) {
            FileManager.writeLines(
                    FacilityProblem.FILE_NAME, updatedLines);
        }

        return found;
    }
}
