/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package sdams.gui.student;

/**
 *
 * @author manuw
 */
public class InstructorRatingForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(InstructorRatingForm.class.getName());

private sdams.model.Student student;
private sdams.service.RatingService ratingService;

    /**
     * Creates new form InstructorRatingForm
     */
    public InstructorRatingForm() {
    initComponents();
    styleForm();
    setupTables();
    adjustColumnWidths();
    setupRatingControls();
    sdams.util.UITheme.apply(this);   // shared team look, see sdams.util.UITheme
}

 

public InstructorRatingForm(sdams.model.Student student) {

    this();

    this.student = student;

    this.ratingService =
            new sdams.service.RatingService(student);

    loadEligibleClasses();
    loadMyRatings();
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

   

private void loadEligibleClasses() {

    if (ratingService == null) {
        return;
    }

    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel)
            tblEligibleClasses.getModel();

    model.setRowCount(0);

    for (String[] classData :
            ratingService.getEligibleClasses()) {

        model.addRow(new Object[]{
            classData[0],
            classData[1],
            classData[3],
            classData[4]
        });
    }
}


private void loadMyRatings() {

    if (ratingService == null) {
        return;
    }

    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel)
            tblMyRatings.getModel();

    model.setRowCount(0);

    for (sdams.model.Rating rating :
            ratingService.getMyRatings()) {

        model.addRow(new Object[]{
            rating.getRatingId(),
            rating.getClassId(),
            rating.getInstructorId(),
            rating.getScore() + " / 5",
            rating.getComment(),
            rating.getRatingDate()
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

    setTitle("SDAMS - Instructor Rating");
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

    // Tabs
    tabRatings.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 13));
    tabRatings.setBackground(background);
    tabRatings.setForeground(dark);

    pnlRateInstructor.setBackground(java.awt.Color.WHITE);
    pnlMyRatings.setBackground(java.awt.Color.WHITE);

    // Section headings
    lblEligibleClasses.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 18));
    lblEligibleClasses.setForeground(dark);

    lblMyRatings.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 18));
    lblMyRatings.setForeground(dark);

    // Section descriptions
    lblRatingInfo.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 12));
    lblRatingInfo.setForeground(muted);

    lblMyRatingsInfo.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 12));
    lblMyRatingsInfo.setForeground(muted);

    // Rating labels
    lblScore.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 13));
    lblScore.setForeground(dark);

    lblComment.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.BOLD, 13));
    lblComment.setForeground(dark);

    // Buttons
    styleButton(btnBack, secondary, dark);
    styleButton(btnRefreshEligible, secondary, dark);
    styleButton(btnRefreshRatings, secondary, dark);

    styleButton(btnSubmitRating,
            primary, java.awt.Color.WHITE);

    // Rating dropdown
    cmbScore.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 13));
    cmbScore.setBackground(java.awt.Color.WHITE);
    cmbScore.setForeground(dark);

    // Comment field
    txtComment.setFont(new java.awt.Font(
            "Segoe UI", java.awt.Font.PLAIN, 13));
    txtComment.setBackground(java.awt.Color.WHITE);
    txtComment.setForeground(dark);

    txtComment.setLineWrap(true);
    txtComment.setWrapStyleWord(true);

    txtComment.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(
                    8, 10, 8, 10));

    // Scroll panes
    javax.swing.JScrollPane[] scrollPanes = {
        jScrollPane1,
        jScrollPane2,
        jScrollPane3
    };

    for (javax.swing.JScrollPane pane : scrollPanes) {

        pane.setBorder(
                javax.swing.BorderFactory.createLineBorder(border));

        pane.getViewport().setBackground(java.awt.Color.WHITE);
    }

    // Tables
    styleTable(tblEligibleClasses);
    styleTable(tblMyRatings);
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

    table.setGridColor(
            new java.awt.Color(226, 232, 240));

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

    tblEligibleClasses.setModel(
            new javax.swing.table.DefaultTableModel(
                    new Object[]{
                        "Class ID",
                        "Class Name",
                        "Instructor ID",
                        "Class Date"
                    }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    });

    tblMyRatings.setModel(
            new javax.swing.table.DefaultTableModel(
                    new Object[]{
                        "Rating ID",
                        "Class ID",
                        "Instructor ID",
                        "Score",
                        "Comment",
                        "Date"
                    }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    });
}


private void adjustColumnWidths() {

    // Eligible classes
    tblEligibleClasses.getColumnModel()
            .getColumn(0).setPreferredWidth(100);

    tblEligibleClasses.getColumnModel()
            .getColumn(1).setPreferredWidth(280);

    tblEligibleClasses.getColumnModel()
            .getColumn(2).setPreferredWidth(130);

    tblEligibleClasses.getColumnModel()
            .getColumn(3).setPreferredWidth(150);

    // My ratings
    tblMyRatings.getColumnModel()
            .getColumn(0).setPreferredWidth(85);

    tblMyRatings.getColumnModel()
            .getColumn(1).setPreferredWidth(85);

    tblMyRatings.getColumnModel()
            .getColumn(2).setPreferredWidth(110);

    tblMyRatings.getColumnModel()
            .getColumn(3).setPreferredWidth(60);

    tblMyRatings.getColumnModel()
            .getColumn(4).setPreferredWidth(320);

    tblMyRatings.getColumnModel()
            .getColumn(5).setPreferredWidth(120);
}


private void setupRatingControls() {

    cmbScore.setModel(
            new javax.swing.DefaultComboBoxModel<>(
                    new String[]{
                        "Select rating",
                        "1 / 5",
                        "2 / 5",
                        "3 / 5",
                        "4 / 5",
                        "5 / 5"
                    }));

    cmbScore.setSelectedIndex(0);

    txtComment.setText("");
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
        tabRatings = new javax.swing.JTabbedPane();
        pnlRateInstructor = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEligibleClasses = new javax.swing.JTable();
        btnRefreshEligible = new javax.swing.JButton();
        lblEligibleClasses = new javax.swing.JLabel();
        lblRatingInfo = new javax.swing.JLabel();
        lblScore = new javax.swing.JLabel();
        lblComment = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtComment = new javax.swing.JTextArea();
        cmbScore = new javax.swing.JComboBox<>();
        btnSubmitRating = new javax.swing.JButton();
        pnlMyRatings = new javax.swing.JPanel();
        lblMyRatings = new javax.swing.JLabel();
        btnRefreshRatings = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblMyRatings = new javax.swing.JTable();
        lblMyRatingsInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnBack.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        lblBreadcrumb.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblBreadcrumb.setText("SDAMS / Student");

        lblTitle.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTitle.setText("\tInstructor Rating");

        lblSubtitle.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblSubtitle.setText("Rate instructors for attended classes and view your previous ratings.");

        tabRatings.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        tblEligibleClasses.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblEligibleClasses);

        btnRefreshEligible.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRefreshEligible.setText("Refresh");
        btnRefreshEligible.addActionListener(this::btnRefreshEligibleActionPerformed);

        lblEligibleClasses.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEligibleClasses.setText("Eligible classes");

        lblRatingInfo.setText("Select an attended class to rate its instructor.");

        lblScore.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblScore.setText("Rating:");

        lblComment.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblComment.setText("Comment:");

        txtComment.setColumns(20);
        txtComment.setRows(5);
        jScrollPane3.setViewportView(txtComment);

        cmbScore.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cmbScore.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbScore.addActionListener(this::cmbScoreActionPerformed);

        btnSubmitRating.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSubmitRating.setText("Submit Rating");
        btnSubmitRating.addActionListener(this::btnSubmitRatingActionPerformed);

        javax.swing.GroupLayout pnlRateInstructorLayout = new javax.swing.GroupLayout(pnlRateInstructor);
        pnlRateInstructor.setLayout(pnlRateInstructorLayout);
        pnlRateInstructorLayout.setHorizontalGroup(
            pnlRateInstructorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRateInstructorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlRateInstructorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEligibleClasses)
                    .addComponent(lblRatingInfo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRefreshEligible))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 891, Short.MAX_VALUE)
            .addGroup(pnlRateInstructorLayout.createSequentialGroup()
                .addComponent(lblComment)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(pnlRateInstructorLayout.createSequentialGroup()
                .addComponent(lblScore)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbScore, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane3)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlRateInstructorLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnSubmitRating, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnlRateInstructorLayout.setVerticalGroup(
            pnlRateInstructorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRateInstructorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlRateInstructorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlRateInstructorLayout.createSequentialGroup()
                        .addComponent(lblEligibleClasses)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblRatingInfo))
                    .addComponent(btnRefreshEligible, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlRateInstructorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblScore)
                    .addComponent(cmbScore, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(lblComment)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSubmitRating, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );

        tabRatings.addTab("Rate Instructor", pnlRateInstructor);

        lblMyRatings.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        lblMyRatings.setText("My ratings");

        btnRefreshRatings.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        btnRefreshRatings.setText("Refresh");
        btnRefreshRatings.addActionListener(this::btnRefreshRatingsActionPerformed);

        tblMyRatings.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblMyRatings);

        lblMyRatingsInfo.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblMyRatingsInfo.setText("View your previously submitted instructor ratings.");

        javax.swing.GroupLayout pnlMyRatingsLayout = new javax.swing.GroupLayout(pnlMyRatings);
        pnlMyRatings.setLayout(pnlMyRatingsLayout);
        pnlMyRatingsLayout.setHorizontalGroup(
            pnlMyRatingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 891, Short.MAX_VALUE)
            .addGroup(pnlMyRatingsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlMyRatingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMyRatings)
                    .addComponent(lblMyRatingsInfo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnRefreshRatings))
        );
        pnlMyRatingsLayout.setVerticalGroup(
            pnlMyRatingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMyRatingsLayout.createSequentialGroup()
                .addGroup(pnlMyRatingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMyRatingsLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(lblMyRatingsInfo))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlMyRatingsLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnlMyRatingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnRefreshRatings, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblMyRatings, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 368, Short.MAX_VALUE)
                .addContainerGap())
        );

        tabRatings.addTab("My Ratings", pnlMyRatings);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(411, 411, 411))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSubtitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(84, 84, 84))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(710, 710, 710)
                                .addComponent(lblBreadcrumb))
                            .addComponent(tabRatings, javax.swing.GroupLayout.PREFERRED_SIZE, 891, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(29, Short.MAX_VALUE))))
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
                .addComponent(tabRatings, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(72, Short.MAX_VALUE))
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

    private void btnRefreshEligibleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshEligibleActionPerformed
loadEligibleClasses();
    }//GEN-LAST:event_btnRefreshEligibleActionPerformed

    private void btnSubmitRatingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitRatingActionPerformed

if (ratingService == null) {
    return;
}

// Check whether a class is selected
int selectedRow = tblEligibleClasses.getSelectedRow();

if (selectedRow == -1) {
    javax.swing.JOptionPane.showMessageDialog(
            this, "Please select a class first.");
    return;
}

// Validate selected rating
int score = cmbScore.getSelectedIndex();

if (score < 1 || score > 5) {
    javax.swing.JOptionPane.showMessageDialog(
            this, "Please select a rating from 1 to 5.");
    return;
}

// Retrieve selected class
int modelRow = tblEligibleClasses.convertRowIndexToModel(
        selectedRow);

String classId = tblEligibleClasses.getModel()
        .getValueAt(modelRow, 0).toString();

String className = tblEligibleClasses.getModel()
        .getValueAt(modelRow, 1).toString();

String comment = txtComment.getText().trim();

// Confirm rating submission
int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Class: " + className
        + "\nRating: " + score + " / 5"
        + "\n\nDo you want to submit this rating?",
        "Confirm Rating",
        javax.swing.JOptionPane.YES_NO_OPTION,
        javax.swing.JOptionPane.QUESTION_MESSAGE);

if (confirm != javax.swing.JOptionPane.YES_OPTION) {
    return;
}

// Submit rating
String result = ratingService.submitRating(
        classId, score, comment);

// Display result
javax.swing.JOptionPane.showMessageDialog(this, result);

// Refresh both tables
loadEligibleClasses();
loadMyRatings();

// Reset input fields if the rating was saved
if (ratingService.hasRatedClass(classId)) {
    cmbScore.setSelectedIndex(0);
    txtComment.setText("");
}

    }//GEN-LAST:event_btnSubmitRatingActionPerformed

    private void btnRefreshRatingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshRatingsActionPerformed

        loadMyRatings();
    }//GEN-LAST:event_btnRefreshRatingsActionPerformed

    private void cmbScoreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbScoreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbScoreActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new InstructorRatingForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnRefreshEligible;
    private javax.swing.JButton btnRefreshRatings;
    private javax.swing.JButton btnSubmitRating;
    private javax.swing.JComboBox<String> cmbScore;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblBreadcrumb;
    private javax.swing.JLabel lblComment;
    private javax.swing.JLabel lblEligibleClasses;
    private javax.swing.JLabel lblMyRatings;
    private javax.swing.JLabel lblMyRatingsInfo;
    private javax.swing.JLabel lblRatingInfo;
    private javax.swing.JLabel lblScore;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel pnlMyRatings;
    private javax.swing.JPanel pnlRateInstructor;
    private javax.swing.JTabbedPane tabRatings;
    private javax.swing.JTable tblEligibleClasses;
    private javax.swing.JTable tblMyRatings;
    private javax.swing.JTextArea txtComment;
    // End of variables declaration//GEN-END:variables
}
