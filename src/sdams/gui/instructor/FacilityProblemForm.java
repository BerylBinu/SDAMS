package sdams.gui.instructor;

import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import sdams.model.FacilityProblem;
import sdams.model.Instructor;
import sdams.service.FacilityProblemService;
import sdams.util.Validator;

/** Instructor-owned facility reports stored in data/problems.txt. */
public class FacilityProblemForm extends javax.swing.JFrame {
    private final Instructor instructor;
    private final FacilityProblemService service = new FacilityProblemService();

    public FacilityProblemForm(Instructor instructor) {
        this.instructor = instructor;
        initComponents();
        setLocationRelativeTo(null);
        tblProblems.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        refresh(service.getProblemsByInstructor(instructor.getId()));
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
        lblTitle = new javax.swing.JLabel();
        lblDescription = new javax.swing.JLabel();
        lblLocation = new javax.swing.JLabel();
        lblSearch = new javax.swing.JLabel();
        txtTitle = new javax.swing.JTextField();
        txtDescription = new javax.swing.JTextField();
        txtLocation = new javax.swing.JTextField();
        txtSearch = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnView = new javax.swing.JButton();
        btnSearch = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        tblProblems = new javax.swing.JTable();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("SDAMS - Facility Problems");

        lblHeading.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        lblHeading.setText("FACILITY PROBLEM REPORTS");

        lblTitle.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblTitle.setText("Title:");

        lblDescription.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblDescription.setText("Description:");

        lblLocation.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblLocation.setText("Location:");

        lblSearch.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        lblSearch.setText("Search:");

        txtTitle.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N

        txtDescription.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N

        txtLocation.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N

        txtSearch.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N

        btnAdd.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnAdd.setText("Add Report");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnUpdate.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnUpdate.setText("Update");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        btnDelete.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnDelete.setText("Delete");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnView.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnView.setText("View All");
        btnView.addActionListener(this::btnViewActionPerformed);

        btnSearch.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnClear.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);

        tblProblems.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Problem ID", "Title", "Description", "Location", "Reported", "Status", "Remarks"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane.setViewportView(tblProblems);

        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(txtTitle))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(txtDescription))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblLocation, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(txtLocation)))
                        .addGap(12, 12, 12))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnAdd)
                                .addGap(18, 18, 18)
                                .addComponent(btnUpdate)
                                .addGap(18, 18, 18)
                                .addComponent(btnDelete)
                                .addGap(18, 18, 18)
                                .addComponent(btnView)
                                .addGap(18, 18, 18)
                                .addComponent(btnClear))
                            .addComponent(lblSearch))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(scrollPane)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnBack)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 672, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnSearch)))))
                .addGap(12, 12, 12))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(263, Short.MAX_VALUE)
                .addComponent(lblHeading)
                .addGap(295, 295, 295))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblHeading)
                .addGap(18, 18, 18)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDescription)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblLocation)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd)
                    .addComponent(btnUpdate)
                    .addComponent(btnDelete)
                    .addComponent(btnView)
                    .addComponent(btnClear))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSearch)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch))
                .addGap(53, 53, 53)
                .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBack)
                .addContainerGap(33, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        goBack();
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) { addReport(); }
    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) { updateReport(); }
    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) { deleteReport(); }
    private void btnViewActionPerformed(java.awt.event.ActionEvent evt) { refresh(service.getProblemsByInstructor(instructor.getId())); }
    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) { refresh(service.searchProblems(instructor.getId(), txtSearch.getText())); }
    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) { clearFields(); }
    private void tblProblemsValueChanged(javax.swing.event.ListSelectionEvent evt) {
        if (!evt.getValueIsAdjusting()) populate();
    }

    private boolean validFields() {
        if (Validator.isEmpty(txtTitle.getText()) || Validator.isEmpty(txtDescription.getText()) || Validator.isEmpty(txtLocation.getText())) {
            message("Fill in title, description and location."); return false;
        }
        if (Validator.containsDelimiter(txtTitle.getText()) || Validator.containsDelimiter(txtDescription.getText())
                || Validator.containsDelimiter(txtLocation.getText())) { message("The | character is not allowed."); return false; }
        return true;
    }

    private void addReport() {
        if (!validFields()) return;
        boolean ok = service.reportProblem(instructor.getId(), txtTitle.getText().trim(), txtDescription.getText().trim(),
                txtLocation.getText().trim(), LocalDate.now().toString());
        message(ok ? "Facility report added." : "Unable to add report.");
        if (ok) { refresh(service.getProblemsByInstructor(instructor.getId())); clearFields(); }
    }

    private void updateReport() {
        FacilityProblem old = selected();
        if (old == null) { message("Select one of your reports to update."); return; }
        if (!validFields()) return;
        FacilityProblem changed = new FacilityProblem(old.getProblemId(), instructor.getId(), txtTitle.getText().trim(),
                txtDescription.getText().trim(), txtLocation.getText().trim(), old.getReportDate(), old.getStatus(), old.getRemarks());
        boolean ok = service.updateProblem(changed);
        message(ok ? "Facility report updated." : "Unable to update report.");
        if (ok) refresh(service.getProblemsByInstructor(instructor.getId()));
    }

    private void deleteReport() {
        FacilityProblem old = selected();
        if (old == null) { message("Select one of your reports to delete."); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete report " + old.getProblemId() + "?", "Confirm delete",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        boolean ok = service.deleteProblem(old.getProblemId(), instructor.getId());
        message(ok ? "Facility report deleted." : "Unable to delete report.");
        if (ok) { refresh(service.getProblemsByInstructor(instructor.getId())); clearFields(); }
    }

    private FacilityProblem selected() {
        int row = tblProblems.getSelectedRow(); if (row < 0) return null;
        String id = tblProblems.getValueAt(row, 0).toString();
        for (FacilityProblem p : service.getProblemsByInstructor(instructor.getId()))
            if (p.getProblemId().equalsIgnoreCase(id)) return p;
        return null;
    }

    private void populate() {
        FacilityProblem p = selected(); if (p == null) return;
        txtTitle.setText(p.getTitle()); txtDescription.setText(p.getDescription()); txtLocation.setText(p.getLocation());
    }

    private void refresh(ArrayList<FacilityProblem> problems) {
        DefaultTableModel tableModel = (DefaultTableModel) tblProblems.getModel();
        tableModel.setRowCount(0);
        for (FacilityProblem p : problems) tableModel.addRow(new Object[]{p.getProblemId(), p.getTitle(), p.getDescription(),
            p.getLocation(), p.getReportDate(), p.getStatus(), p.getRemarks()});
    }

    private void clearFields() { txtTitle.setText(""); txtDescription.setText(""); txtLocation.setText(""); tblProblems.clearSelection(); }
    private void message(String text) { JOptionPane.showMessageDialog(this, text); }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JButton btnView;
    private javax.swing.JLabel lblDescription;
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblLocation;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tblProblems;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtLocation;
    private javax.swing.JTextField txtSearch;
    private javax.swing.JTextField txtTitle;
    // End of variables declaration//GEN-END:variables
}
