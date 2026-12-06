
package sdams.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.DateTimeException;
import java.util.ArrayList;
import java.util.Locale;
import sdams.model.Student;
import sdams.model.Booking;
import sdams.model.Payment;
import sdams.model.PaymentStatus;
import sdams.util.FileManager;

public class StudentPaymentService {

    private final Student student;
    private final BookingService bookingService;

    // Constructor
    public StudentPaymentService(Student student) {
        this.student = student;
        this.bookingService = new BookingService(student);
    }

    // Read all payment records
    private ArrayList<Payment> getAllPayments() {

        ArrayList<Payment> payments = new ArrayList<>();

        for (String line :
                FileManager.readLines(Payment.FILE_NAME)) {

            Payment payment = Payment.fromFileLine(line);

            if (payment != null) {
                payments.add(payment);
            }
        }

        return payments;
    }

    // View payments belonging to the logged-in student
    public ArrayList<Payment> getMyPayments() {

        ArrayList<Payment> myPayments = new ArrayList<>();

        for (Payment payment : getAllPayments()) {

            if (payment.getStudentId().equals(student.getId())) {
                myPayments.add(payment);
            }
        }

        return myPayments;
    }

    // Check whether a booking has already been paid
    public boolean isBookingPaid(String bookingId) {

        for (Payment payment : getMyPayments()) {

            if (payment.getBookingId().equals(bookingId)
                    && payment.getStatus() == PaymentStatus.PAID) {

                return true;
            }
        }

        return false;
    }

    // Get the fee of a registered class
    public double getBookingFee(String bookingId) {

        Booking booking =
                bookingService.findMyBooking(bookingId);

        if (booking == null) {
            return -1;
        }

        String[] classData =
                bookingService.findClass(booking.getClassId());

        if (classData == null) {
            return -1;
        }

        try {

            double fee = Double.parseDouble(classData[8]);

            if (!Double.isFinite(fee) || fee <= 0) {
                return -1;
            }

            return fee;

        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Check whether a booking is eligible for payment
    private String validatePayment(Booking booking) {

        if (booking == null) {
            return "Booking not found.";
        }

        if (!booking.getStatus().equals("BOOKED")) {
            return "Only active bookings can be paid.";
        }

        if (isBookingPaid(booking.getBookingId())) {
            return "This booking has already been paid.";
        }

        String[] classData =
                bookingService.findClass(booking.getClassId());

        if (classData == null) {
            return "Class not found.";
        }

        if (!classData[9].equals("OPEN")) {
            return "This class is not open for payment.";
        }

        try {

            LocalDate date = LocalDate.parse(classData[4]);
            LocalTime time = LocalTime.parse(classData[5]);

            if (!date.atTime(time).isAfter(LocalDateTime.now())) {
                return "This class has already started.";
            }

        } catch (DateTimeException e) {
            return "Invalid class date or time.";
        }

        if (getBookingFee(booking.getBookingId()) <= 0) {
            return "Invalid class fee.";
        }

        return null;
    }

    // Display bookings that are eligible for payment
    public ArrayList<Booking> getUnpaidBookings() {

        ArrayList<Booking> unpaidBookings = new ArrayList<>();

        for (Booking booking : bookingService.getMyBookings()) {

            if (validatePayment(booking) == null) {
                unpaidBookings.add(booking);
            }
        }

        return unpaidBookings;
    }

    // Make a payment
    public String makePayment(String bookingId) {

        if (bookingId == null || bookingId.trim().isEmpty()) {
            return "Please select a booking.";
        }

        Booking booking =
                bookingService.findMyBooking(bookingId);

        String error = validatePayment(booking);

        if (error != null) {
            return error;
        }

        double amount = getBookingFee(bookingId);

        String paymentId = FileManager.generateId(
                Payment.FILE_NAME, Payment.ID_PREFIX);

        Payment payment = new Payment(
                paymentId,
                bookingId,
                student.getId(),
                amount,
                LocalDate.now().toString(),
                PaymentStatus.PAID
        );

        // Ensure amount uses a decimal point
        String line = payment.getPaymentId() + "|"
                + payment.getBookingId() + "|"
                + payment.getStudentId() + "|"
                + String.format(Locale.US, "%.2f",
                        payment.getAmount()) + "|"
                + payment.getPaymentDate() + "|"
                + payment.getStatus().name();

        // Save payment
        FileManager.appendLine(Payment.FILE_NAME, line);

        // Verify that the payment was saved
        if (!FileManager.readLines(Payment.FILE_NAME)
                .contains(line)) {

            return "Unable to verify that payment was saved.";
        }

        return "Payment successful!";
    }

    // Filter payments by keyword and status
    public ArrayList<Payment> filterPayments(
            String keyword, PaymentStatus status) {

        ArrayList<Payment> results = new ArrayList<>();

        if (keyword == null) {
            keyword = "";
        }

        keyword = keyword.trim().toLowerCase(Locale.ROOT);

        for (Payment payment : getMyPayments()) {

            boolean matchesKeyword =
                    payment.getPaymentId()
                            .toLowerCase(Locale.ROOT)
                            .contains(keyword)
                    || payment.getBookingId()
                            .toLowerCase(Locale.ROOT)
                            .contains(keyword)
                    || payment.getPaymentDate()
                            .contains(keyword);

            boolean matchesStatus =
                    status == null
                    || payment.getStatus() == status;

            if (matchesKeyword && matchesStatus) {
                results.add(payment);
            }
        }

        return results;
    }
}
