package sdams;

import java.util.ArrayList;
import sdams.model.Payment;
import sdams.service.RevenueReportService;

/** Temporary test for the Revenue Report. Read-only, does not change any file. */
public class RevenueReportTest {
    public static void main(String[] args) {
        RevenueReportService service = new RevenueReportService();

        System.out.println("Years with payments: " + service.getAvailableYears());

        System.out.println("\n--- Monthly: November 2026 ---");
        ArrayList<Payment> nov = service.getPaidPayments(2026, 11);
        for (Payment p : nov) {
            System.out.println("  " + p + "  student: " + service.getStudentName(p.getStudentId()));
        }
        System.out.println("  Registrations: " + service.getRegistrations(nov));
        System.out.printf("  Revenue: RM %.2f%n", service.getTotalRevenue(nov));

        System.out.println("\n--- Yearly: 2026, month by month ---");
        for (int m = 1; m <= 12; m++) {
            ArrayList<Payment> list = service.getPaidPayments(2026, m);
            System.out.printf("  %-10s %d registrations  RM %.2f%n",
                    RevenueReportService.MONTHS[m - 1],
                    service.getRegistrations(list), service.getTotalRevenue(list));
        }
        ArrayList<Payment> year = service.getPaidPayments(2026, 0);
        System.out.println("  YEAR TOTAL: " + service.getRegistrations(year) + " registrations, RM "
                + String.format("%.2f", service.getTotalRevenue(year)));
    }
}
