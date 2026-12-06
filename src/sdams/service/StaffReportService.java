package sdams.service;

import java.util.ArrayList;
import sdams.model.Role;
import sdams.model.User;
import sdams.util.Validator;

/**
 * Manager feature: Staff Report (view and search).
 * Shows Administrators, Instructors, Facilities Officers and Attendance Officers,
 * filtered by role and name, with the total of each role.
 *
 * Read-only: it never changes users.txt.
 */
public class StaffReportService {

    private final UserService userService = new UserService();

    /**
     * Returns staff matching the filters, grouped by role (Administrators first, then
     * Instructors, ...).
     *
     * role: the role to show, or null for all staff roles.
     * name: part of a name to search for (not case-sensitive), or empty for everyone.
     */
    public ArrayList<User> filterStaff(Role role, String name) {
        ArrayList<User> allUsers = userService.getAllUsers();
        ArrayList<User> results = new ArrayList<>();

        String keyword = Validator.isEmpty(name) ? "" : name.trim().toLowerCase();

        // Loop over the roles in enum order so the report is grouped by role
        for (Role r : Role.values()) {
            if (!r.isStaff()) {
                continue;                       // skip MANAGER and STUDENT
            }
            if (role != null && r != role) {
                continue;                       // skip roles not chosen in the filter
            }
            for (User u : allUsers) {
                if (u.getRole() == r && u.getName().toLowerCase().contains(keyword)) {
                    results.add(u);
                }
            }
        }
        return results;
    }

    /** Every staff member (no filters). */
    public ArrayList<User> getAllStaff() {
        return filterStaff(null, "");
    }

    /** How many users in the list have this role. */
    public int countByRole(ArrayList<User> staff, Role role) {
        int count = 0;
        for (User u : staff) {
            if (u.getRole() == role) {
                count++;
            }
        }
        return count;
    }
}
