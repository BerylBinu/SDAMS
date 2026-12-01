package sdams.service;

import java.util.ArrayList;
import sdams.model.Administrator;
import sdams.model.Role;
import sdams.model.User;
import sdams.util.FileManager;

/**
 * Manager feature: Manage Administrators (add, view, search, update, delete).
 * Administrators are stored in users.txt with role ADMINISTRATOR and ID prefix A.
 *
 * Shared code (checks, update, delete, search) is inherited from AccountService,
 * the same parent used by StaffService and StudentAccountService.
 *
 * add/update/delete return an error message, or null if it worked.
 */
public class AdminService extends AccountService {

    // ===================== VIEW =====================

    /** Every administrator in users.txt. */
    public ArrayList<Administrator> getAllAdmins() {
        ArrayList<Administrator> admins = new ArrayList<>();

        for (User u : userService.getAllUsers()) {          // userService is inherited
            if (u.getRole() == Role.ADMINISTRATOR) {
                // Safe cast: a user with role ADMINISTRATOR was created as an Administrator
                admins.add((Administrator) u);
            }
        }
        return admins;
    }

    /** Returns the administrator with this ID, or null if not found. */
    public Administrator findById(String id) {
        for (Administrator a : getAllAdmins()) {
            if (a.getId().equalsIgnoreCase(id.trim())) {
                return a;
            }
        }
        return null;
    }

    // ===================== SEARCH =====================

    /** Finds admins whose ID, name, username, email or phone contains the keyword. */
    public ArrayList<Administrator> searchAdmins(String keyword) {
        ArrayList<Administrator> results = new ArrayList<>();

        for (Administrator a : getAllAdmins()) {
            if (matchesKeyword(a, keyword)) {               // inherited
                results.add(a);
            }
        }
        return results;
    }

    // ===================== ADD =====================

    public String addAdmin(String name, String username, String password,
                           String email, String phone) {
        String error = checkDetails(name, username, password, email, phone, null);   // inherited
        if (error != null) {
            return error;
        }

        String id = FileManager.generateId(USERS_FILE, Role.ADMINISTRATOR.getIdPrefix());
        Administrator admin = new Administrator(id, name.trim(), username.trim(),
                password, email.trim(), phone.trim());

        FileManager.appendLine(USERS_FILE, admin.toFileLine());
        return null;
    }

    // ===================== UPDATE =====================

    public String updateAdmin(String id, String name, String username, String password,
                              String email, String phone) {
        Administrator admin = findById(id);
        if (admin == null) {
            return "Administrator " + id + " not found.";
        }
        return updateAccount(admin, name, username, password, email, phone);         // inherited
    }

    // ===================== DELETE =====================

    public String deleteAdmin(String id) {
        Administrator admin = findById(id);
        if (admin == null) {
            return "Administrator " + id + " not found.";
        }
        return deleteAccount(admin);                                                  // inherited
    }

    // ===================== REQUIRED BY AccountService =====================

    /**
     * Administrator version of the abstract method from AccountService.
     * No other file stores an administrator's ID, so an admin can always be deleted.
     */
    @Override
    protected String findRecordsUsing(User admin) {
        return null;
    }
}
