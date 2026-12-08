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

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("SDAMS - Facility Problems");
        lblHeading.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblHeading.setText("FACILITY PROBLEM REPORTS");
        lblTitle.setText("Title:");
        lblDescription.setText("Description:");
        lblLocation.setText("Location:");
        lblSearch.setText("Search:");
        btnAdd.setText("Add Report");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        btnUpdate.setText("Update");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        btnDelete.setText("Delete");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        btnView.setText("View All");
        btnView.addActionListener(this::btnViewActionPerformed);
        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);
        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);
        tblProblems.setModel(new DefaultTableModel(new Object[][]{},
                new String[]{"Problem ID", "Title", "Description", "Location", "Reported", "Status", "Remarks"}) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        tblProblems.getSelectionModel().addListSelectionListener(this::tblProblemsValueChanged);
        scrollPane.setViewportView(tblProblems);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addContainerGap().addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblHeading)
                .addGroup(layout.createSequentialGroup().addComponent(lblTitle, 95, 95, 95).addComponent(txtTitle, 0, 700, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addComponent(lblDescription, 95, 95, 95).addComponent(txtDescription, 0, 700, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addComponent(lblLocation, 95, 95, 95).addComponent(txtLocation, 0, 700, Short.MAX_VALUE))
                .addGroup(layout.createSequentialGroup().addComponent(btnAdd).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnUpdate).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnDelete).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnView).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnClear))
                .addGroup(layout.createSequentialGroup().addComponent(lblSearch, 95, 95, 95).addComponent(txtSearch, 0, 500, Short.MAX_VALUE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnSearch))
                .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 795, Short.MAX_VALUE))
            .addContainerGap()));
        layout.setVerticalGroup(layout.createSequentialGroup().addContainerGap()
            .addComponent(lblHeading).addGap(12)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblTitle).addComponent(txtTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblDescription).addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblLocation).addComponent(txtLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(btnAdd).addComponent(btnUpdate).addComponent(btnDelete).addComponent(btnView).addComponent(btnClear))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblSearch).addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(btnSearch))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(scrollPane, 0, 300, Short.MAX_VALUE).addContainerGap());
        pack();
    }// </editor-fold>//GEN-END:initComponents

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
    private javax.swing.JButton btnAdd, btnClear, btnDelete, btnSearch, btnUpdate, btnView;
    private javax.swing.JLabel lblDescription, lblHeading, lblLocation, lblSearch, lblTitle;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tblProblems;
    private javax.swing.JTextField txtDescription, txtLocation, txtSearch, txtTitle;
    // End of variables declaration//GEN-END:variables
}
