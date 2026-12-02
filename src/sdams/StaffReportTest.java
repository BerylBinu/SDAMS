package sdams;

import java.util.ArrayList;
import sdams.model.Role;
import sdams.model.User;
import sdams.service.StaffReportService;

/** Temporary test for the Staff Report. Read-only, does not change any file. */
public class StaffReportTest {
    public static void main(String[] args) {
        StaffReportService service = new StaffReportService();

        print("All staff", service.getAllStaff(), service);
        print("Role = Administrator", service.filterStaff(Role.ADMINISTRATOR, ""), service);
        print("Name contains 'li'", service.filterStaff(null, "li"), service);
        print("Administrator AND name 'tan'", service.filterStaff(Role.ADMINISTRATOR, "tan"), service);
        print("Name 'zzz' (no match)", service.filterStaff(null, "zzz"), service);
    }

    private static void print(String title, ArrayList<User> staff, StaffReportService service) {
        System.out.println("--- " + title + " ---");
        for (User u : staff) {
            System.out.println("  " + u);
        }
        for (Role r : Role.values()) {
            if (r.isStaff()) {
                System.out.println("  Total " + r + ": " + service.countByRole(staff, r));
            }
        }
        System.out.println("  TOTAL: " + staff.size() + "\n");
    }
}
