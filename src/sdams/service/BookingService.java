
package sdams.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Locale;
import sdams.model.Booking;
import sdams.model.Student;
import sdams.model.Payment;
import sdams.model.PaymentStatus;
import sdams.util.FileManager;

public class BookingService {

    private static final String BOOKING_FILE = "bookings.txt";
    private static final String CLASS_FILE = "classes.txt";

    // Currently logged-in student
    private final Student student;

    // Constructor
    public BookingService(Student student) {
        this.student = student;
    }

    // Read all bookings
    private ArrayList<Booking> getAllBookings() {

        ArrayList<Booking> bookings = new ArrayList<>();

        for (String line : FileManager.readLines(BOOKING_FILE)) {
            bookings.add(Booking.fromFileLine(line));
        }

        return bookings;
    }

    // View bookings belonging to the logged-in student
    public ArrayList<Booking> getMyBookings() {

        ArrayList<Booking> myBookings = new ArrayList<>();

        for (Booking booking : getAllBookings()) {

            if (booking.getStudentId().equals(student.getId())) {
                myBookings.add(booking);
            }
        }

        return myBookings;
    }

    // Find a class using its ID
    public String[] findClass(String classId) {

        for (String line : FileManager.readLines(CLASS_FILE)) {

            String[] parts = line.split("\\|", -1);

            if (parts.length == 10
                    && parts[0].equals(classId)) {
                return parts;
            }
        }

        return null;
    }

    // Check whether a class has started
    private boolean hasStarted(String[] classData) {

        LocalDate date = LocalDate.parse(classData[4]);
        LocalTime start = LocalTime.parse(classData[5]);

        return !date.atTime(start).isAfter(
                java.time.LocalDateTime.now());
    }

    // Count active bookings for a class
    public int countBookings(String classId) {

        int count = 0;

        for (Booking booking : getAllBookings()) {

            if (booking.getClassId().equals(classId)
                    && booking.getStatus().equals("BOOKED")) {

                count++;
            }
        }

        return count;
    }

    // Calculate available seats
    public int getAvailableSeats(String classId) {

        String[] classData = findClass(classId);

        if (classData == null) {
            return 0;
        }

        int capacity = Integer.parseInt(classData[7]);

        return Math.max(0, capacity - countBookings(classId));
    }

    // Check whether student already booked the class
    public boolean hasDuplicateBooking(String classId) {

        for (Booking booking : getMyBookings()) {

            if (booking.getClassId().equals(classId)
                    && booking.getStatus().equals("BOOKED")) {

                return true;
            }
        }

        return false;
    }

    // Search available classes by ID, name or discipline
    public ArrayList<String[]> searchClasses(String keyword) {

        ArrayList<String[]> results = new ArrayList<>();

        if (keyword == null) {
            keyword = "";
        }

        keyword = keyword.trim().toLowerCase(Locale.ROOT);

        for (String line : FileManager.readLines(CLASS_FILE)) {

            String[] parts = line.split("\\|", -1);

            if (parts.length != 10) {
                continue;
            }

            try {

                if (!parts[9].equals("OPEN")
                        || hasStarted(parts)
                        || getAvailableSeats(parts[0]) <= 0) {
                    continue;
                }

                if (parts[0].toLowerCase(Locale.ROOT).contains(keyword)
                        || parts[1].toLowerCase(Locale.ROOT).contains(keyword)
                        || parts[2].toLowerCase(Locale.ROOT).contains(keyword)) {

                    results.add(parts);
                }

            } catch (IllegalArgumentException
                    | java.time.DateTimeException e) {

                // Ignore invalid class records
            }
        }

        return results;
    }

    // Validate whether a new class can be booked
    private String validateClass(String classId) {

        if (classId == null || classId.trim().isEmpty()) {
            return "Please select a class.";
        }

        String[] classData = findClass(classId);

        if (classData == null) {
            return "Class not found.";
        }

        if (!classData[9].equals("OPEN")) {
            return "This class is not open for booking.";
        }

        try {

            if (hasStarted(classData)) {
                return "This class has already started.";
            }

            if (hasDuplicateBooking(classId)) {
                return "You have already booked this class.";
            }

            if (getAvailableSeats(classId) <= 0) {
                return "This class is already full.";
            }

        } catch (IllegalArgumentException
                | java.time.DateTimeException e) {

            return "Invalid class or booking data.";
        }

        return null;
    }
    
private String generateBookingId() {

    int highest = 0;

    // Check existing booking IDs
    for (String line : FileManager.readLines(BOOKING_FILE)) {

        String[] parts = line.split("\\|", -1);

        if (parts.length > 0 && parts[0].matches("B[0-9]+")) {

            int number = Integer.parseInt(
                    parts[0].substring(1));

            highest = Math.max(highest, number);
        }
    }

    // Check booking IDs referenced in payments
    for (String line : FileManager.readLines("payments.txt")) {

        String[] parts = line.split("\\|", -1);

        if (parts.length > 1 && parts[1].matches("B[0-9]+")) {

            int number = Integer.parseInt(
                    parts[1].substring(1));

            highest = Math.max(highest, number);
        }
    }

    // Generate the next available booking ID
    return "B" + String.format(
            java.util.Locale.ROOT, "%04d", highest + 1);
}


    // Book a new class
    public String bookClass(String classId) {

        String error = validateClass(classId);

        if (error != null) {
            return error;
        }

        String bookingId = generateBookingId();

        Booking booking = new Booking(
                bookingId,
                student.getId(),
                classId,
                LocalDate.now().toString(),
                "BOOKED"
        );

        FileManager.appendLine(
                BOOKING_FILE, booking.toFileLine());

        if (!FileManager.readLines(BOOKING_FILE)
                .contains(booking.toFileLine())) {

            return "Unable to verify that booking was saved.";
        }

        return "Class booked successfully!";
    }

    // Find a booking belonging to the logged-in student
    public Booking findMyBooking(String bookingId) {

        for (Booking booking : getMyBookings()) {

            if (booking.getBookingId().equals(bookingId)) {
                return booking;
            }
        }

        return null;
    }

    // Check whether a booking has an active payment
    private boolean hasPaid(String bookingId) {

        for (String line :
                FileManager.readLines(Payment.FILE_NAME)) {

            Payment payment = Payment.fromFileLine(line);

            if (payment != null
                    && payment.getBookingId().equals(bookingId)
                    && payment.getStudentId().equals(student.getId())
                    && payment.getStatus() == PaymentStatus.PAID) {

                return true;
            }
        }

        return false;
    }

    // Update an existing booking record
    private boolean updateBooking(Booking updatedBooking) {

        ArrayList<String> lines =
                FileManager.readLines(BOOKING_FILE);

        for (int i = 0; i < lines.size(); i++) {

            Booking booking =
                    Booking.fromFileLine(lines.get(i));

            if (booking.getBookingId().equals(
                    updatedBooking.getBookingId())
                    && booking.getStudentId().equals(
                            student.getId())) {

                lines.set(i, updatedBooking.toFileLine());

                FileManager.writeLines(BOOKING_FILE, lines);

                return FileManager.readLines(BOOKING_FILE)
                        .equals(lines);
            }
        }

        return false;
    }

    // Reschedule an existing booking
    public String rescheduleBooking(String bookingId,
                                    String newClassId) {

        Booking booking = findMyBooking(bookingId);

        if (booking == null) {
            return "Booking not found.";
        }

        if (!booking.getStatus().equals("BOOKED")) {
            return "Only active bookings can be rescheduled.";
        }

        if (booking.getClassId().equals(newClassId)) {
            return "Please select a different class.";
        }

        String[] oldClass = findClass(booking.getClassId());

        if (oldClass == null) {
            return "Original class not found.";
        }

        try {
            if (hasStarted(oldClass)) {
                return "Cannot reschedule a class that has started.";
            }
        } catch (java.time.DateTimeException e) {
            return "Invalid original class date or time.";
        }

        if (hasPaid(bookingId)) {
            return "Paid bookings require payment review first.";
        }

        String error = validateClass(newClassId);

        if (error != null) {
            return error;
        }

        booking.setClassId(newClassId);

        if (updateBooking(booking)) {
            return "Booking rescheduled successfully!";
        }

        return "Unable to update booking.";
    }

    // Cancel an existing booking
    public String cancelBooking(String bookingId) {

        Booking booking = findMyBooking(bookingId);

        if (booking == null) {
            return "Booking not found.";
        }

        if (!booking.getStatus().equals("BOOKED")) {
            return "This booking is not active.";
        }

        String[] classData = findClass(booking.getClassId());

        if (classData == null) {
            return "Original class not found.";
        }

        try {
            if (!classData[9].equals("CANCELLED")
                    && hasStarted(classData)) {
                return "Cannot cancel a class that has started.";
            }
        } catch (java.time.DateTimeException e) {
            return "Invalid class date or time.";
        }

        if (hasPaid(bookingId)) {
            return "Paid bookings require payment review first.";
        }

        booking.setStatus("CANCELLED");

        if (updateBooking(booking)) {
            return "Booking cancelled successfully!";
        }

        return "Unable to cancel booking.";
    }
}
