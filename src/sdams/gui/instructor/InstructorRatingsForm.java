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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("SDAMS - Student Ratings");
        lblHeading.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblHeading.setText("STUDENT RATINGS");
        lblSearch.setText("Search by rating, student, class, score, comment or date:");
        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        btnViewAll.setText("View All");
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);
        txtSearch.addActionListener(this::txtSearchActionPerformed);
        tblRatings.setModel(new DefaultTableModel(new Object[][]{},
                new String[]{"Rating ID", "Student ID", "Class ID", "Score", "Comment", "Date"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        scrollPane.setViewportView(tblRatings);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addContainerGap().addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblHeading)
                .addGroup(layout.createSequentialGroup().addComponent(lblSearch).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(txtSearch, 0, 260, Short.MAX_VALUE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnSearch).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnViewAll))
                .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 810, Short.MAX_VALUE))
            .addContainerGap()));
        layout.setVerticalGroup(layout.createSequentialGroup().addContainerGap()
            .addComponent(lblHeading).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblSearch).addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(btnSearch).addComponent(btnViewAll))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(scrollPane, 0, 350, Short.MAX_VALUE).addContainerGap());
        pack();
    }// </editor-fold>//GEN-END:initComponents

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
    private javax.swing.JButton btnSearch, btnViewAll;
    private javax.swing.JLabel lblHeading, lblSearch;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tblRatings;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
