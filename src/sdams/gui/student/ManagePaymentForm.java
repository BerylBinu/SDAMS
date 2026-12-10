/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package sdams.gui.student;

/**
 *
 * @author manuw
 */
public class ManagePaymentForm extends javax.swing.JFrame {

private sdams.model.Student student;
private sdams.service.StudentPaymentService paymentService;
private sdams.service.BookingService bookingService;

    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManagePaymentForm.class.getName());

    /**
     * Creates new form ManagePaymentForm
     */
    public ManagePaymentForm() {
    initComponents();
    styleForm();
    setupTables();
    adjustColumnWidths();
    setupFilters();
    sdams.util.UITheme.apply(this);   // shared team look, see sdams.util.UITheme
}


public ManagePaymentForm(sdams.model.Student student) {

    this();

    this.student = student;

    this.paymentService =
            new sdams.service.StudentPaymentService(student);

    this.bookingService =
            new sdams.service.BookingService(student);

    loadUnpaidBookings();
    loadPaymentHistory();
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


private void loadUnpaidBookings() {

    if (paymentService == null || bookingService == null) {
        return;
    }

    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel)
            tblUnpaidBookings.getModel();

    model.setRowCount(0);

    for (sdams.model.Booking booking :
            paymentService.getUnpaidBookings()) {

        String[] classData =
                bookingService.findClass(booking.getClassId());

        if (classData == null) {
            continue;
        }

        double fee = paymentService.getBookingFee(
                booking.getBookingId());

        model.addRow(new Object[]{
            booking.getBookingId(),
            classData[1],
            classData[4],
            String.format(java.util.Locale.ROOT, "%.2f", fee)
        });
    }
}


private void loadPaymentHistory() {

    if (paymentService == null) {
        return;
    }

    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel)
            tblPaymentHistory.getModel();

    model.setRowCount(0);

    for (sdams.model.Payment payment :
            paymentService.getMyPayments()) {

        model.addRow(new Object[]{
            payment.getPaymentId(),
            payment.getBookingId(),
            String.format(java.util.Locale.ROOT,
                    "%.2f", payment.getAmount()),
            payment.getPaymentDate(),
            payment.getStatus()
        });
    }
}


private void styleForm() {

    java.awt.Color background = new java.awt.Color(243, 244, 246);
    java.awt.Color dark = new java.awt.Color(30, 41, 59);
    java.awt.Color muted = new java.awt.Color(100, 116, 139);
    java.awt.Color border = new java.awt.Color(203, 213, 225);
    java.awt.Color primary = new java.awt.Color(71, 85, 105);
    java.awt.Color secondary = new java.awt.Color(226, 232, 240);

    setTitle("SDAMS - Manage Payment");
    setLocationRelativeTo(null);
    setResizable(false);

    getContentPane().setBackground(background);

    // Header
    lblTitle.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 28));
    lblTitle.setForeground(dark);

    lblSubtitle.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 13));
    lblSubtitle.setForeground(muted);

    lblBreadcrumb.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 12));
    lblBreadcrumb.setForeground(muted);

    // Tabbed pane
    tabPayments.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 13));
    tabPayments.setBackground(background);
    tabPayments.setForeground(dark);

    pnlMakePayment.setBackground(java.awt.Color.WHITE);
    pnlPaymentHistory.setBackground(java.awt.Color.WHITE);

    // Section headings
    lblUnpaidBookings.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 18));
    lblUnpaidBookings.setForeground(dark);

    lblPaymentHistory.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 18));
    lblPaymentHistory.setForeground(dark);

    // Section descriptions
    lblPaymentInfo.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 12));
    lblPaymentInfo.setForeground(muted);

    lblHistoryInfo.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 12));
    lblHistoryInfo.setForeground(muted);

    // Buttons
    styleButton(btnBack, secondary, dark);
    styleButton(btnRefreshUnpaid, secondary, dark);
    styleButton(btnRefreshHistory, secondary, dark);
    styleButton(btnMakePayment, primary, java.awt.Color.WHITE);
    styleButton(btnFilterPayments, primary, java.awt.Color.WHITE);

    // Search field
    txtSearchPayments.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 13));
    txtSearchPayments.setBackground(java.awt.Color.WHITE);
    txtSearchPayments.setForeground(dark);
    txtSearchPayments.setBorder(
            javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(border),
                    javax.swing.BorderFactory.createEmptyBorder(
                            6, 10, 6, 10)));

    // Payment status dropdown
    cmbPaymentStatus.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 13));
    cmbPaymentStatus.setBackground(java.awt.Color.WHITE);
    cmbPaymentStatus.setForeground(dark);

    // Scroll panes
    jScrollPane1.setBorder(
            javax.swing.BorderFactory.createLineBorder(border));
    jScrollPane2.setBorder(
            javax.swing.BorderFactory.createLineBorder(border));

    jScrollPane1.getViewport().setBackground(java.awt.Color.WHITE);
    jScrollPane2.getViewport().setBackground(java.awt.Color.WHITE);

    // Tables
    styleTable(tblUnpaidBookings);
    styleTable(tblPaymentHistory);
}



private void styleButton(javax.swing.JButton button,
        java.awt.Color background,
        java.awt.Color foreground) {

    button.setUI(
            new javax.swing.plaf.basic.BasicButtonUI());

    button.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 13));

    button.setBackground(background);
    button.setForeground(foreground);
    button.setFocusPainted(false);
    button.setContentAreaFilled(true);
    button.setOpaque(true);

    button.setCursor(new java.awt.Cursor(
            java.awt.Cursor.HAND_CURSOR));

    button.setBorder(
            javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(
                            new java.awt.Color(203, 213, 225)),
                    javax.swing.BorderFactory.createEmptyBorder(
                            8, 16, 8, 16)));
}



private void styleTable(javax.swing.JTable table) {

    table.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 13));

    table.setForeground(new java.awt.Color(30, 41, 59));
    table.setBackground(java.awt.Color.WHITE);

    table.setRowHeight(32);
    table.setFillsViewportHeight(true);

    table.setShowVerticalLines(false);
    table.setShowHorizontalLines(true);
    table.setGridColor(new java.awt.Color(226, 232, 240));

    table.setSelectionBackground(
            new java.awt.Color(219, 234, 254));
    table.setSelectionForeground(
            new java.awt.Color(30, 41, 59));

    table.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION);

    // Table header
    table.getTableHeader().setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 13));

    table.getTableHeader().setBackground(
            new java.awt.Color(226, 232, 240));

    table.getTableHeader().setForeground(
            new java.awt.Color(30, 41, 59));

    table.getTableHeader().setReorderingAllowed(false);

    table.getTableHeader().setPreferredSize(
            new java.awt.Dimension(0, 36));

    // Alternating row colours
    table.setDefaultRenderer(
            Object.class,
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

                component.setBackground(row % 2 == 0
                        ? java.awt.Color.WHITE
                        : new java.awt.Color(248, 250, 252));

                component.setForeground(
                        new java.awt.Color(30, 41, 59));
            }

            setBorder(
                    javax.swing.BorderFactory.createEmptyBorder(
                            0, 10, 0, 10));

            return component;
        }
    });
}


private void setupTables() {

    // Unpaid bookings table
    tblUnpaidBookings.setModel(
            new javax.swing.table.DefaultTableModel(
                    new Object[]{
                        "Booking ID",
                        "Class Name",
                        "Class Date",
                        "Amount (RM)"
                    }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    });

    // Payment history table
    tblPaymentHistory.setModel(
            new javax.swing.table.DefaultTableModel(
                    new Object[]{
                        "Payment ID",
                        "Booking ID",
                        "Amount (RM)",
                        "Payment Date",
                        "Status"
                    }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    });
}


private void adjustColumnWidths() {

    // Unpaid bookings table
    tblUnpaidBookings.getColumnModel()
            .getColumn(0).setPreferredWidth(110);

    tblUnpaidBookings.getColumnModel()
            .getColumn(1).setPreferredWidth(280);

    tblUnpaidBookings.getColumnModel()
            .getColumn(2).setPreferredWidth(150);

    tblUnpaidBookings.getColumnModel()
            .getColumn(3).setPreferredWidth(140);

    // Payment history table
    tblPaymentHistory.getColumnModel()
            .getColumn(0).setPreferredWidth(110);

    tblPaymentHistory.getColumnModel()
            .getColumn(1).setPreferredWidth(110);

    tblPaymentHistory.getColumnModel()
            .getColumn(2).setPreferredWidth(130);

    tblPaymentHistory.getColumnModel()
            .getColumn(3).setPreferredWidth(170);

    tblPaymentHistory.getColumnModel()
            .getColumn(4).setPreferredWidth(130);
}




private void setupFilters() {

    txtSearchPayments.setText("");

    cmbPaymentStatus.setModel(
            new javax.swing.DefaultComboBoxModel<>(
                    new String[]{
                        "All Statuses",
                        "Paid",
                        "Refunded"
                    }));

    cmbPaymentStatus.setSelectedIndex(0);

    cmbPaymentStatus.setPreferredSize(
            new java.awt.Dimension(140, 34));

    cmbPaymentStatus.setMinimumSize(
            new java.awt.Dimension(140, 34));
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
        tabPayments = new javax.swing.JTabbedPane();
        pnlMakePayment = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblUnpaidBookings = new javax.swing.JTable();
        btnRefreshUnpaid = new javax.swing.JButton();
        btnMakePayment = new javax.swing.JButton();
        lblUnpaidBookings = new javax.swing.JLabel();
        lblPaymentInfo = new javax.swing.JLabel();
        pnlPaymentHistory = new javax.swing.JPanel();
        lblPaymentHistory = new javax.swing.JLabel();
        btnRefreshHistory = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPaymentHistory = new javax.swing.JTable();
        txtSearchPayments = new javax.swing.JTextField();
        btnFilterPayments = new javax.swing.JButton();
        lblHistoryInfo = new javax.swing.JLabel();
        cmbPaymentStatus = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SDAMS - Manage Payment");

        btnBack.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        lblBreadcrumb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblBreadcrumb.setText("SDAMS / Student");

        lblTitle.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTitle.setText("Manage Payment");

        lblSubtitle.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblSubtitle.setText("Make payments for your registered classes and view payment history.");

        tabPayments.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        tblUnpaidBookings.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblUnpaidBookings);

        btnRefreshUnpaid.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        btnRefreshUnpaid.setText("Refresh");
        btnRefreshUnpaid.addActionListener(this::btnRefreshUnpaidActionPerformed);

        btnMakePayment.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        btnMakePayment.setText("Make Payment");
        btnMakePayment.addActionListener(this::btnMakePaymentActionPerformed);

        lblUnpaidBookings.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        lblUnpaidBookings.setText("Unpaid bookings");

        lblPaymentInfo.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblPaymentInfo.setText("Select a registered class to make a payment.");

        javax.swing.GroupLayout pnlMakePaymentLayout = new javax.swing.GroupLayout(pnlMakePayment);
        pnlMakePayment.setLayout(pnlMakePaymentLayout);
        pnlMakePaymentLayout.setHorizontalGroup(
            pnlMakePaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMakePaymentLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMakePaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMakePaymentLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnMakePayment, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlMakePaymentLayout.createSequentialGroup()
                        .addGroup(pnlMakePaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblUnpaidBookings)
                            .addComponent(lblPaymentInfo))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRefreshUnpaid))))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 891, Short.MAX_VALUE)
        );
        pnlMakePaymentLayout.setVerticalGroup(
            pnlMakePaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMakePaymentLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMakePaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlMakePaymentLayout.createSequentialGroup()
                        .addComponent(lblUnpaidBookings)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblPaymentInfo))
                    .addComponent(btnRefreshUnpaid, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnMakePayment, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        tabPayments.addTab("Make Payment", pnlMakePayment);

        lblPaymentHistory.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblPaymentHistory.setText("\tPayment history");

        btnRefreshHistory.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRefreshHistory.setText("Refresh");
        btnRefreshHistory.addActionListener(this::btnRefreshHistoryActionPerformed);

        tblPaymentHistory.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblPaymentHistory);

        txtSearchPayments.addActionListener(this::txtSearchPaymentsActionPerformed);

        btnFilterPayments.setText("Filter");
        btnFilterPayments.addActionListener(this::btnFilterPaymentsActionPerformed);

        lblHistoryInfo.setText("View and filter your previous payments.");

        cmbPaymentStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout pnlPaymentHistoryLayout = new javax.swing.GroupLayout(pnlPaymentHistory);
        pnlPaymentHistory.setLayout(pnlPaymentHistoryLayout);
        pnlPaymentHistoryLayout.setHorizontalGroup(
            pnlPaymentHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2)
            .addGroup(pnlPaymentHistoryLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPaymentHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPaymentHistory)
                    .addComponent(lblHistoryInfo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRefreshHistory))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPaymentHistoryLayout.createSequentialGroup()
                .addComponent(txtSearchPayments, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbPaymentStatus, 0, 105, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnFilterPayments, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnlPaymentHistoryLayout.setVerticalGroup(
            pnlPaymentHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPaymentHistoryLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPaymentHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnRefreshHistory, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlPaymentHistoryLayout.createSequentialGroup()
                        .addComponent(lblPaymentHistory, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblHistoryInfo)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlPaymentHistoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearchPayments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFilterPayments)
                    .addComponent(cmbPaymentStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 346, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        tabPayments.addTab("Payment History", pnlPaymentHistory);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(301, 301, 301))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSubtitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(84, 84, 84))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(tabPayments, javax.swing.GroupLayout.PREFERRED_SIZE, 891, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(29, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblBreadcrumb)
                        .addGap(32, 32, 32))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBreadcrumb))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addGap(12, 12, 12)
                .addComponent(tabPayments, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(46, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed

        if (student == null) {
        new StudentMenu().setVisible(true);
    } else {
        new StudentMenu(student).setVisible(true);
    }

    this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnRefreshUnpaidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshUnpaidActionPerformed
       
loadUnpaidBookings();

    }//GEN-LAST:event_btnRefreshUnpaidActionPerformed

    private void btnMakePaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMakePaymentActionPerformed

        
if (paymentService == null) {
    return;
}

// Check whether a booking is selected
int selectedRow = tblUnpaidBookings.getSelectedRow();

if (selectedRow == -1) {
    javax.swing.JOptionPane.showMessageDialog(
            this, "Please select a booking first.");
    return;
}

int modelRow = tblUnpaidBookings.convertRowIndexToModel(
        selectedRow);

// Retrieve booking information
String bookingId = tblUnpaidBookings.getModel()
        .getValueAt(modelRow, 0).toString();

String className = tblUnpaidBookings.getModel()
        .getValueAt(modelRow, 1).toString();

String amount = tblUnpaidBookings.getModel()
        .getValueAt(modelRow, 3).toString();

// Confirm payment
int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Booking ID: " + bookingId
        + "\nClass: " + className
        + "\nAmount: RM " + amount
        + "\n\nDo you want to confirm this payment?",
        "Confirm Payment",
        javax.swing.JOptionPane.YES_NO_OPTION,
        javax.swing.JOptionPane.QUESTION_MESSAGE);

if (confirm != javax.swing.JOptionPane.YES_OPTION) {
    return;
}

// Process payment
String result = paymentService.makePayment(bookingId);

// Display result
javax.swing.JOptionPane.showMessageDialog(this, result);

// Refresh both tables
loadUnpaidBookings();
loadPaymentHistory();

    }//GEN-LAST:event_btnMakePaymentActionPerformed

    private void btnRefreshHistoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshHistoryActionPerformed
        
txtSearchPayments.setText("");
cmbPaymentStatus.setSelectedIndex(0);

loadPaymentHistory();

    }//GEN-LAST:event_btnRefreshHistoryActionPerformed

    private void txtSearchPaymentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchPaymentsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchPaymentsActionPerformed

    private void btnFilterPaymentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterPaymentsActionPerformed
        
if (paymentService == null) {
    return;
}

// Get search keyword
String keyword = txtSearchPayments.getText().trim();

// Get selected payment status
sdams.model.PaymentStatus status = null;

switch (cmbPaymentStatus.getSelectedIndex()) {

    case 1:
        status = sdams.model.PaymentStatus.PAID;
        break;

    case 2:
        status = sdams.model.PaymentStatus.REFUNDED;
        break;

    default:
        status = null;
        break;
}

// Retrieve filtered payments
javax.swing.table.DefaultTableModel model =
        (javax.swing.table.DefaultTableModel)
        tblPaymentHistory.getModel();

model.setRowCount(0);

for (sdams.model.Payment payment :
        paymentService.filterPayments(keyword, status)) {

    model.addRow(new Object[]{
        payment.getPaymentId(),
        payment.getBookingId(),
        String.format(java.util.Locale.ROOT,
                "%.2f", payment.getAmount()),
        payment.getPaymentDate(),
        payment.getStatus()
    });
}

    }//GEN-LAST:event_btnFilterPaymentsActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new ManagePaymentForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnFilterPayments;
    private javax.swing.JButton btnMakePayment;
    private javax.swing.JButton btnRefreshHistory;
    private javax.swing.JButton btnRefreshUnpaid;
    private javax.swing.JComboBox<String> cmbPaymentStatus;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBreadcrumb;
    private javax.swing.JLabel lblHistoryInfo;
    private javax.swing.JLabel lblPaymentHistory;
    private javax.swing.JLabel lblPaymentInfo;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUnpaidBookings;
    private javax.swing.JPanel pnlMakePayment;
    private javax.swing.JPanel pnlPaymentHistory;
    private javax.swing.JTabbedPane tabPayments;
    private javax.swing.JTable tblPaymentHistory;
    private javax.swing.JTable tblUnpaidBookings;
    private javax.swing.JTextField txtSearchPayments;
    // End of variables declaration//GEN-END:variables
}
