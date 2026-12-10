/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package sdams.gui.student;
import java.awt.Color;

/**
 *
 * @author manuw
 */
public class BookClassesForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BookClassesForm.class.getName());

    /**
     * Creates new form BookClassesForm
     */
    
    private sdams.model.Student student;
    private sdams.service.BookingService bookingService;

    // Constructor for independent GUI testing
    public BookClassesForm() {
    initComponents();
    styleForm();
    setupTables();
    adjustColumnWidths();
    sdams.util.UITheme.apply(this);   // shared team look, see sdams.util.UITheme
}

    // Constructor for authenticated students
    

public BookClassesForm(sdams.model.Student student) {
    this();

    this.student = student;

    this.bookingService =
            new sdams.service.BookingService(student);

    loadAvailableClasses("");
    loadMyBookings();
    backOnClose();
}

/** Clicking the window's X does the same as Back, instead of closing the whole program. */
private void backOnClose() {
    setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
    addWindowListener(new java.awt.event.WindowAdapter() {
        @Override
        public void windowClosing(java.awt.event.WindowEvent e) {
            btnBack.doClick();
        }
    });
}




private void loadAvailableClasses(String keyword) {

    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel)
            tblAvailableClasses.getModel();

    // Clear existing table rows
    model.setRowCount(0);

    // Retrieve classes from BookingService
    for (String[] classData :
            bookingService.searchClasses(keyword)) {

        int availableSeats =
                bookingService.getAvailableSeats(classData[0]);

        model.addRow(new Object[] {
            classData[0],
            classData[1],
            classData[2],
            classData[4],
            classData[5],
            classData[6],
            availableSeats,
            classData[8]
        });
    }
}
  

private void loadMyBookings() {

    if (bookingService == null) {
        return;
    }

    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel)
            tblMyBookings.getModel();

    // Clear existing rows
    model.setRowCount(0);

    // Retrieve the student's bookings
    for (sdams.model.Booking booking :
            bookingService.getMyBookings()) {

        String[] classData =
                bookingService.findClass(
                        booking.getClassId());

        String className = "Unknown Class";

        if (classData != null) {
            className = classData[1];
        }

        model.addRow(new Object[] {
            booking.getBookingId(),
            booking.getClassId(),
            className,
            booking.getBookingDate(),
            booking.getStatus()
        });
    }
}

private void setupTables() {

    tblAvailableClasses.setModel(
            new javax.swing.table.DefaultTableModel(
                    new Object[][] {},
                    new String[] {
                        "Class ID",
                        "Class Name",
                        "Discipline",
                        "Date",
                        "Start Time",
                        "End Time",
                        "Available Seats",
                        "Fee (RM)"
                    }) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    });

    tblMyBookings.setModel(
            new javax.swing.table.DefaultTableModel(
                    new Object[][] {},
                    new String[] {
                        "Booking ID",
                        "Class ID",
                        "Class Name",
                        "Booking Date",
                        "Status"
                    }) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    });
}


private void adjustColumnWidths() {

    // Available Classes table
    tblAvailableClasses.getColumnModel()
            .getColumn(0).setPreferredWidth(75);

    tblAvailableClasses.getColumnModel()
            .getColumn(1).setPreferredWidth(190);

    tblAvailableClasses.getColumnModel()
            .getColumn(2).setPreferredWidth(110);

    tblAvailableClasses.getColumnModel()
            .getColumn(3).setPreferredWidth(110);

    tblAvailableClasses.getColumnModel()
            .getColumn(4).setPreferredWidth(85);

    tblAvailableClasses.getColumnModel()
            .getColumn(5).setPreferredWidth(85);

    tblAvailableClasses.getColumnModel()
            .getColumn(6).setPreferredWidth(120);

    tblAvailableClasses.getColumnModel()
            .getColumn(7).setPreferredWidth(90);

    // My Bookings table
    tblMyBookings.getColumnModel()
            .getColumn(0).setPreferredWidth(100);

    tblMyBookings.getColumnModel()
            .getColumn(1).setPreferredWidth(90);

    tblMyBookings.getColumnModel()
            .getColumn(2).setPreferredWidth(260);

    tblMyBookings.getColumnModel()
            .getColumn(3).setPreferredWidth(150);

    tblMyBookings.getColumnModel()
            .getColumn(4).setPreferredWidth(130);
}

    
    private void styleForm() {

        setTitle("SDAMS - Book Classes");

        java.awt.Color background =
                new java.awt.Color(243, 244, 246);

        java.awt.Color textColour =
                new java.awt.Color(30, 41, 59);

        java.awt.Color secondaryText =
                new java.awt.Color(100, 116, 139);

        java.awt.Color primary =
                new java.awt.Color(71, 85, 105);

        java.awt.Color neutral =
                new java.awt.Color(241, 245, 249);

        // Window and panels
        getContentPane().setBackground(background);

        pnlAvailableClasses.setBackground(java.awt.Color.WHITE);
        pnlMyBookings.setBackground(java.awt.Color.WHITE);

        // Heading fonts
        lblTitle.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 28));

        lblReservations.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 18));

        lblSubtitle.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 14));

        lblBreadcrumb.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 13));

        lblBookingInfo.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 13));

        // Heading colours
        lblTitle.setForeground(textColour);
        lblReservations.setForeground(textColour);
        lblSubtitle.setForeground(secondaryText);
        lblBreadcrumb.setForeground(secondaryText);
        lblBookingInfo.setForeground(secondaryText);

        
        // Tabs
Color tabSelectedBg = new Color(214, 226, 240);   // soft blue-gray
Color tabUnselectedBg = new Color(232, 236, 241); // light gray
Color tabSelectedText = new Color(24, 43, 73);    // dark navy
Color tabUnselectedText = new Color(70, 70, 70);  // dark gray

tabBookings.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
tabBookings.setBackground(new Color(245, 247, 250));
tabBookings.setForeground(tabUnselectedText);

tabBookings.setBackgroundAt(0, tabSelectedBg);
tabBookings.setForegroundAt(0, tabSelectedText);

tabBookings.setBackgroundAt(1, tabUnselectedBg);
tabBookings.setForegroundAt(1, tabUnselectedText);

// Update colors when user switches tabs
tabBookings.addChangeListener(e -> {
    int selected = tabBookings.getSelectedIndex();

    for (int i = 0; i < tabBookings.getTabCount(); i++) {
        if (i == selected) {
            tabBookings.setBackgroundAt(i, tabSelectedBg);
            tabBookings.setForegroundAt(i, tabSelectedText);
        } else {
            tabBookings.setBackgroundAt(i, tabUnselectedBg);
            tabBookings.setForegroundAt(i, tabUnselectedText);
        }
    }
});
    


        // Search field
        txtSearch.setText("");

        txtSearch.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 14));

        txtSearch.setBackground(java.awt.Color.WHITE);
        txtSearch.setForeground(textColour);
        txtSearch.setCaretColor(textColour);

        txtSearch.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(
                        new java.awt.Color(203, 213, 225)),
                    javax.swing.BorderFactory.createEmptyBorder(
                        3, 8, 3, 8)
                )
        );

        txtSearch.setToolTipText(
                "Search by class ID, name or discipline");

        // Neutral buttons
        styleButton(btnBack, neutral, textColour);
        styleButton(btnRefreshClasses, neutral, textColour);
        styleButton(btnRefreshBookings, neutral, textColour);
        styleButton(btnReschedule, neutral, textColour);

        // Primary buttons
        styleButton(btnSearch, primary, java.awt.Color.WHITE);
        styleButton(btnBookClass, primary, java.awt.Color.WHITE);

        // Cancellation button
        styleButton(btnCancelBooking,
                new java.awt.Color(180, 83, 83),
                java.awt.Color.WHITE);

        // Tables
        styleTable(tblAvailableClasses);
        styleTable(tblMyBookings);

        setLocationRelativeTo(null);
    }

    private void styleButton(javax.swing.JButton button,
                             java.awt.Color background,
                             java.awt.Color foreground) {

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());

        // Slightly smaller font prevents clipping
        button.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 13));

        button.setForeground(foreground);
        button.setBackground(background);

        button.setFocusPainted(true);
        button.setContentAreaFilled(true);
        button.setOpaque(true);

        // Smaller padding to fit existing dimensions
        button.setMargin(new java.awt.Insets(2, 6, 2, 6));

        button.setBorder(
                javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(
                        new java.awt.Color(203, 213, 225)),
                    javax.swing.BorderFactory.createEmptyBorder(
                        3, 6, 3, 6)
                )
        );

        button.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR));

        // Simple hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(background.darker());
                }
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(background);
            }
        });
    }

    private void styleTable(javax.swing.JTable table) {

        table.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 13));

        table.setRowHeight(32);

        table.setBackground(java.awt.Color.WHITE);

        table.setForeground(
                new java.awt.Color(30, 41, 59));

        table.setGridColor(
                new java.awt.Color(226, 232, 240));

        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);

        // Selected row
        table.setSelectionBackground(
                new java.awt.Color(219, 234, 254));

        table.setSelectionForeground(
                new java.awt.Color(30, 41, 59));

        // Table header
        table.getTableHeader().setFont(
                new java.awt.Font(
                    "Segoe UI", java.awt.Font.BOLD, 13));

        table.getTableHeader().setBackground(
                new java.awt.Color(232, 237, 243));

        table.getTableHeader().setForeground(
                new java.awt.Color(51, 65, 85));

        table.getTableHeader().setReorderingAllowed(false);

        table.getTableHeader().setPreferredSize(
                new java.awt.Dimension(
                    table.getTableHeader().getPreferredSize().width,
                    34));

        table.setSelectionMode(
                javax.swing.ListSelectionModel.SINGLE_SELECTION);

        table.setRowSelectionAllowed(true);
        table.setColumnSelectionAllowed(false);
        table.setFillsViewportHeight(true);

        // Alternating row colours
        table.setDefaultRenderer(Object.class,
                new javax.swing.table.DefaultTableCellRenderer() {

            @Override
            public java.awt.Component getTableCellRendererComponent(
                    javax.swing.JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                java.awt.Component component =
                        super.getTableCellRendererComponent(
                            table, value, isSelected,
                            hasFocus, row, column);

                if (!isSelected) {
                    component.setBackground(
                            row % 2 == 0
                            ? java.awt.Color.WHITE
                            : new java.awt.Color(248, 250, 252));
                }

                return component;
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnBack = new javax.swing.JButton();
        lblBreadcrumb = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        tabBookings = new javax.swing.JTabbedPane();
        pnlAvailableClasses = new javax.swing.JPanel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAvailableClasses = new javax.swing.JTable();
        btnRefreshClasses = new javax.swing.JButton();
        btnBookClass = new javax.swing.JButton();
        pnlMyBookings = new javax.swing.JPanel();
        lblReservations = new javax.swing.JLabel();
        lblBookingInfo = new javax.swing.JLabel();
        btnRefreshBookings = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblMyBookings = new javax.swing.JTable();
        btnReschedule = new javax.swing.JButton();
        btnCancelBooking = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnBack.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        lblBreadcrumb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblBreadcrumb.setText("SDAMS / Student");

        lblTitle.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTitle.setText("\tBook Classes");

        lblSubtitle.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblSubtitle.setText("\tBrowse available classes and manage your bookings.");

        tabBookings.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        txtSearch.setText("Search classes...");

        btnSearch.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        tblAvailableClasses.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblAvailableClasses);

        btnRefreshClasses.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        btnRefreshClasses.setText("Refresh");
        btnRefreshClasses.addActionListener(this::btnRefreshClassesActionPerformed);

        btnBookClass.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        btnBookClass.setText("Book Selected Class");
        btnBookClass.addActionListener(this::btnBookClassActionPerformed);

        javax.swing.GroupLayout pnlAvailableClassesLayout = new javax.swing.GroupLayout(pnlAvailableClasses);
        pnlAvailableClasses.setLayout(pnlAvailableClassesLayout);
        pnlAvailableClassesLayout.setHorizontalGroup(
            pnlAvailableClassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAvailableClassesLayout.createSequentialGroup()
                .addComponent(txtSearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSearch))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlAvailableClassesLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRefreshClasses, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBookClass, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 891, Short.MAX_VALUE)
        );
        pnlAvailableClassesLayout.setVerticalGroup(
            pnlAvailableClassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAvailableClassesLayout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addGroup(pnlAvailableClassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlAvailableClassesLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(txtSearch)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(pnlAvailableClassesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBookClass, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRefreshClasses, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(11, Short.MAX_VALUE))
        );

        tabBookings.addTab("Available Classes", pnlAvailableClasses);

        lblReservations.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblReservations.setText("Your reservations");

        lblBookingInfo.setText("View and manage your registered classes.");

        btnRefreshBookings.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRefreshBookings.setText("Refresh");
        btnRefreshBookings.addActionListener(this::btnRefreshBookingsActionPerformed);

        tblMyBookings.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblMyBookings);

        btnReschedule.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnReschedule.setText("Reschedule");
        btnReschedule.addActionListener(this::btnRescheduleActionPerformed);

        btnCancelBooking.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancelBooking.setText("Cancel Booking");
        btnCancelBooking.addActionListener(this::btnCancelBookingActionPerformed);

        javax.swing.GroupLayout pnlMyBookingsLayout = new javax.swing.GroupLayout(pnlMyBookings);
        pnlMyBookings.setLayout(pnlMyBookingsLayout);
        pnlMyBookingsLayout.setHorizontalGroup(
            pnlMyBookingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMyBookingsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMyBookingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMyBookingsLayout.createSequentialGroup()
                        .addGroup(pnlMyBookingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblBookingInfo)
                            .addComponent(lblReservations))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRefreshBookings))
                    .addGroup(pnlMyBookingsLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnReschedule)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCancelBooking))))
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 891, Short.MAX_VALUE)
        );
        pnlMyBookingsLayout.setVerticalGroup(
            pnlMyBookingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMyBookingsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMyBookingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlMyBookingsLayout.createSequentialGroup()
                        .addComponent(lblReservations)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblBookingInfo))
                    .addComponent(btnRefreshBookings, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlMyBookingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnReschedule, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                    .addComponent(btnCancelBooking, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(16, 16, 16))
        );

        tabBookings.addTab("My Bookings", pnlMyBookings);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTitle, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblSubtitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(tabBookings, javax.swing.GroupLayout.PREFERRED_SIZE, 891, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 23, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnBack)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblBreadcrumb)
                        .addGap(32, 32, 32))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBack)
                    .addComponent(lblBreadcrumb))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addGap(12, 12, 12)
                .addComponent(tabBookings, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(46, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefreshBookingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshBookingsActionPerformed
        loadMyBookings();
    }//GEN-LAST:event_btnRefreshBookingsActionPerformed

    private void btnRescheduleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRescheduleActionPerformed
        
if (bookingService == null) {
    return;
}

// Check whether a booking is selected
int selectedRow = tblMyBookings.getSelectedRow();

if (selectedRow == -1) {
    javax.swing.JOptionPane.showMessageDialog(
            this, "Please select a booking first.");
    return;
}

int modelRow = tblMyBookings.convertRowIndexToModel(
        selectedRow);

// Retrieve selected booking details
String bookingId = tblMyBookings.getModel()
        .getValueAt(modelRow, 0).toString();

String currentClassId = tblMyBookings.getModel()
        .getValueAt(modelRow, 1).toString();

String currentClassName = tblMyBookings.getModel()
        .getValueAt(modelRow, 2).toString();

String status = tblMyBookings.getModel()
        .getValueAt(modelRow, 4).toString();

// Prevent rescheduling cancelled bookings
if (!status.equals("BOOKED")) {
    javax.swing.JOptionPane.showMessageDialog(
            this, "Only active bookings can be rescheduled.");
    return;
}

// Prepare available class options
java.util.ArrayList<String> options =
        new java.util.ArrayList<>();

java.util.ArrayList<String> classIds =
        new java.util.ArrayList<>();

for (String[] classData :
        bookingService.searchClasses("")) {

    String classId = classData[0];

    // Exclude current class and full classes
    if (classId.equals(currentClassId)
            || bookingService.getAvailableSeats(classId) <= 0) {
        continue;
    }

    options.add(classId + " - " + classData[1]
            + " | " + classData[4]
            + " | RM" + classData[8]);

    classIds.add(classId);
}

// Check whether alternatives exist
if (options.isEmpty()) {
    javax.swing.JOptionPane.showMessageDialog(
            this, "No alternative classes are available.");
    return;
}

// Display class selection dialog
String selectedClass = (String)
        javax.swing.JOptionPane.showInputDialog(
                this,
                "Current class: " + currentClassName
                + "\nSelect a new class:",
                "Reschedule Booking",
                javax.swing.JOptionPane.QUESTION_MESSAGE,
                null,
                options.toArray(new String[0]),
                options.get(0));

// Stop if student cancels
if (selectedClass == null) {
    return;
}

// Retrieve new class ID
int selectedIndex = options.indexOf(selectedClass);

String newClassId = classIds.get(selectedIndex);

// Perform rescheduling
String result = bookingService.rescheduleBooking(
        bookingId, newClassId);

// Display result
javax.swing.JOptionPane.showMessageDialog(this, result);

// Refresh both tables
loadMyBookings();
loadAvailableClasses(txtSearch.getText().trim());

    }//GEN-LAST:event_btnRescheduleActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        if (bookingService == null) {
    return;
}

loadAvailableClasses(txtSearch.getText().trim());
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnRefreshClassesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshClassesActionPerformed
        if (bookingService == null) {
    return;
}

txtSearch.setText("");
loadAvailableClasses("");
    }//GEN-LAST:event_btnRefreshClassesActionPerformed

    private void btnBookClassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookClassActionPerformed
        
if (bookingService == null) {
    return;
}

// Check whether a class is selected
int selectedRow = tblAvailableClasses.getSelectedRow();

if (selectedRow == -1) {
    javax.swing.JOptionPane.showMessageDialog(
            this,
            "Please select a class first.");
    return;
}

int modelRow = tblAvailableClasses.convertRowIndexToModel(
        selectedRow);

// Retrieve selected class information
String classId = tblAvailableClasses.getModel()
        .getValueAt(modelRow, 0).toString();

String className = tblAvailableClasses.getModel()
        .getValueAt(modelRow, 1).toString();

String fee = tblAvailableClasses.getModel()
        .getValueAt(modelRow, 7).toString();

// Confirm booking
int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Do you want to book " + className + "?\n"
        + "Fee: RM" + fee,
        "Confirm Booking",
        javax.swing.JOptionPane.YES_NO_OPTION);

// Stop if student selects No
if (confirm != javax.swing.JOptionPane.YES_OPTION) {
    return;
}

// Perform booking
String result = bookingService.bookClass(classId);

// Display result
javax.swing.JOptionPane.showMessageDialog(this, result);

// Refresh available classes
loadAvailableClasses(txtSearch.getText().trim());
loadMyBookings();
    }//GEN-LAST:event_btnBookClassActionPerformed

    private void btnCancelBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelBookingActionPerformed
        
if (bookingService == null) {
    return;
}

// Check whether a booking is selected
int selectedRow = tblMyBookings.getSelectedRow();

if (selectedRow == -1) {
    javax.swing.JOptionPane.showMessageDialog(
            this, "Please select a booking first.");
    return;
}

int modelRow = tblMyBookings.convertRowIndexToModel(
        selectedRow);

// Retrieve selected booking details
String bookingId = tblMyBookings.getModel()
        .getValueAt(modelRow, 0).toString();

String className = tblMyBookings.getModel()
        .getValueAt(modelRow, 2).toString();

// Confirm cancellation
int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Are you sure you want to cancel your booking for "
        + className + "?\nBooking ID: " + bookingId,
        "Confirm Cancellation",
        javax.swing.JOptionPane.YES_NO_OPTION,
        javax.swing.JOptionPane.WARNING_MESSAGE);

if (confirm != javax.swing.JOptionPane.YES_OPTION) {
    return;
}

// Cancel the booking
String result = bookingService.cancelBooking(bookingId);

// Display the result
javax.swing.JOptionPane.showMessageDialog(this, result);

// Refresh both tables
loadMyBookings();
loadAvailableClasses(txtSearch.getText().trim());

    }//GEN-LAST:event_btnCancelBookingActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        
if (student == null) {
    new StudentMenu().setVisible(true);
} else {
    new StudentMenu(student).setVisible(true);
}

this.dispose();

    }//GEN-LAST:event_btnBackActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new BookClassesForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnBookClass;
    private javax.swing.JButton btnCancelBooking;
    private javax.swing.JButton btnRefreshBookings;
    private javax.swing.JButton btnRefreshClasses;
    private javax.swing.JButton btnReschedule;
    private javax.swing.JButton btnSearch;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBookingInfo;
    private javax.swing.JLabel lblBreadcrumb;
    private javax.swing.JLabel lblReservations;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlAvailableClasses;
    private javax.swing.JPanel pnlMyBookings;
    private javax.swing.JTabbedPane tabBookings;
    private javax.swing.JTable tblAvailableClasses;
    private javax.swing.JTable tblMyBookings;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
