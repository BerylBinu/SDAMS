package sdams.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import sdams.model.Payment;
import sdams.model.PaymentStatus;
import sdams.model.User;
import sdams.util.FileManager;

/**
 * Manager feature: Revenue Report (view and search).
 * Monthly or yearly revenue, with the number of class registrations and total revenue.
 *
 * Reads payments.txt (written by the Student feature). Read-only.
 * Only PAID payments count. REFUNDED payments are not revenue.
 * Each paid payment is for one booking, so number of paid payments = class registrations.
 */
public class RevenueReportService {

    public static final String[] MONTHS = {
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    };

    private final UserService userService = new UserService();

    /** Every payment in payments.txt. Broken lines are skipped. */
    public ArrayList<Payment> getAllPayments() {
        ArrayList<Payment> payments = new ArrayList<>();
        for (String line : FileManager.readLines(Payment.FILE_NAME)) {
            Payment p = Payment.fromFileLine(line);
            if (p != null) {
                payments.add(p);
            }
        }
        return payments;
    }

    /**
     * PAID payments in a year, or in one month of that year.
     * month: 1-12 for one month, or 0 for the whole year.
     */
    public ArrayList<Payment> getPaidPayments(int year, int month) {
        ArrayList<Payment> results = new ArrayList<>();

        for (Payment p : getAllPayments()) {
            if (p.getStatus() != PaymentStatus.PAID) {
                continue;                               // refunds are not revenue
            }
            LocalDate date = parseDate(p.getPaymentDate());
            if (date == null || date.getYear() != year) {
                continue;
            }
            if (month == 0 || date.getMonthValue() == month) {
                results.add(p);
            }
        }
        return results;
    }

    /** Adds up the amounts of a list of payments. */
    public double getTotalRevenue(ArrayList<Payment> payments) {
        double total = 0;
        for (Payment p : payments) {
            total += p.getAmount();
        }
        return total;
    }

    /** Number of class registrations = number of paid payments. */
    public int getRegistrations(ArrayList<Payment> payments) {
        return payments.size();
    }

    /** Every year that has at least one payment, newest first. Used to fill the Year dropdown. */
    public ArrayList<Integer> getAvailableYears() {
        ArrayList<Integer> years = new ArrayList<>();
        for (Payment p : getAllPayments()) {
            LocalDate date = parseDate(p.getPaymentDate());
            if (date != null && !years.contains(date.getYear())) {
                years.add(date.getYear());
            }
        }
        if (years.isEmpty()) {
            years.add(LocalDate.now().getYear());       // no payments yet: show this year
        }
        Collections.sort(years);
        Collections.reverse(years);
        return years;
    }

    /** The student's name for a student ID, or "Unknown" if they no longer exist. */
    public String getStudentName(String studentId) {
        for (User u : userService.getAllUsers()) {
            if (u.getId().equals(studentId)) {
                return u.getName();
            }
        }
        return "Unknown";
    }

    /** Turns "2026-11-20" into a LocalDate, or null if the text is not a valid date. */
    private LocalDate parseDate(String text) {
        try {
            return LocalDate.parse(text);
        } catch (DateTimeParseException e) {
            return null;
        }
    }
}
