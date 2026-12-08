package sdams;

import sdams.model.FacilityProblem;
import sdams.model.ProblemStatus;
import sdams.service.FacilitiesService;

public class FacilitiesModelTest {

    public static void main(String[] args) {
        FacilitiesService service = new FacilitiesService();

        boolean updated = service.updateProblem(
                "FP0001", ProblemStatus.RESOLVED, "Mat secured.");
        System.out.println("Updated: " + updated);

        for (FacilityProblem problem : service.searchProblems("fp0001")) {
            System.out.println(problem.getProblemId() + " - "
                    + problem.getTitle() + " - " + problem.getStatus().name());
            System.out.println("Remarks: " + problem.getRemarks());
        }
    }
}