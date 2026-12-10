package sdams.gui.instructor;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import sdams.model.Instructor;
import sdams.model.InstructorRating;
import sdams.service.InstructorRatingService;

/** Read-only view of student ratings for the signed-in instructor. */
public class InstructorRatingsForm extends javax.swing.JFrame {
    private final Instructor instructor;
    private final InstructorRatingService service = new InstructorRatingService();

    public InstructorRatingsForm(Instructor instructor) {
        this.instructor = instructor;
        initComponents();
        setLocationRelativeTo(null);
        displayRatings(service.getRatingsByInstructor(instructor.getId()));
        backOnClose();
        sdams.util.UITheme.apply(this);   // shared team look, see sdams.util.UITheme
    }

    /** Back button: return to the Instructor menu. */
    private void goBack() {
        new InstructorMenu(instructor).setVisible(true);
        this.dispose();
    }

    /** Makes the window's X go back to the menu instead of just closing. */
    private void backOnClose() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                goBack();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblHeading = new javax.swing.JLabel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnViewAll = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        tblRatings = new javax.swing.JTable();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("SDAMS - Student Ratings");

        lblHeading.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        lblHeading.setText("STUDENT RATINGS");

        lblSearch.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        lblSearch.setText("Search by rating, student, class, score, comment or date:");

        txtSearch.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        txtSearch.addActionListener(this::txtSearchActionPerformed);

        btnSearch.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnViewAll.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnViewAll.setText("View All");
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);

        tblRatings.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Rating ID", "Student ID", "Class ID", "Score", "Comment", "Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane.setViewportView(tblRatings);

        btnBack.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnBack))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblHeading)
                            .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 810, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblSearch)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                                .addGap(18, 18, 18)
                                .addComponent(btnSearch)
                                .addGap(18, 18, 18)
                                .addComponent(btnViewAll)))))
                .addGap(12, 12, 12))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSearch)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch)
                    .addComponent(btnViewAll))
                .addGap(18, 18, 18)
                .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnBack)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        goBack();
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        displayRatings(service.searchRatings(instructor.getId(), txtSearch.getText()));
    }
    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {
        displayRatings(service.getRatingsByInstructor(instructor.getId()));
    }
    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) { btnSearchActionPerformed(evt); }

    private void displayRatings(ArrayList<InstructorRating> ratings) {
        DefaultTableModel model = (DefaultTableModel) tblRatings.getModel();
        model.setRowCount(0);
        for (InstructorRating rating : ratings) model.addRow(new Object[]{rating.getRatingId(), rating.getStudentId(),
            rating.getClassId(), rating.getScore(), rating.getComment(), rating.getRatingDate()});
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnViewAll;
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tblRatings;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
