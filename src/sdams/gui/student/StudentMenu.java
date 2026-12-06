/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package sdams.gui.student;

/**
 *
 * @author manuw
 */
public class StudentMenu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StudentMenu.class.getName());

    /**
     * Creates new form StudentMenu
     */

    private sdams.model.Student student;

    // Default constructor for GUI testing
    public StudentMenu() {
        initComponents();
        styleDashboard();
    }

    // Constructor for logged-in students
    public StudentMenu(sdams.model.Student student) {
        this();
        this.student = student;

        lblWelcome.setText("Welcome, " + student.getName());
    }


    
    private void styleDashboard() {

        // Window settings
        setTitle("SDAMS - Student Menu");

        // Theme colours
        java.awt.Color background =
                new java.awt.Color(243, 244, 246);

        java.awt.Color textColour =
                new java.awt.Color(30, 41, 59);

        java.awt.Color secondaryText =
                new java.awt.Color(100, 116, 139);

        getContentPane().setBackground(background);

        // Heading fonts
        lblTitle.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 28));

        lblDashboard.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 18));

        lblWelcome.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.PLAIN, 16));

        // Heading colours
        lblTitle.setForeground(textColour);
        lblDashboard.setForeground(textColour);
        lblWelcome.setForeground(secondaryText);

        // Centre headings
        lblTitle.setHorizontalAlignment(
                javax.swing.SwingConstants.CENTER);

        lblDashboard.setHorizontalAlignment(
                javax.swing.SwingConstants.CENTER);

        lblWelcome.setHorizontalAlignment(
                javax.swing.SwingConstants.CENTER);

        // Main navigation buttons
        styleCard(btnBookClasses,
                "Book Classes",
                "Book, search, reschedule and cancel");

        styleCard(btnManagePayment,
                "Manage Payment",
                "Make payments and view payment history");

        styleCard(btnInstructorRating,
                "Instructor Rating",
                "Rate instructors and view feedback");

        // Logout button
        btnLogout.setUI(
                new javax.swing.plaf.basic.BasicButtonUI());

        btnLogout.setText("Logout");

        btnLogout.setFont(new java.awt.Font(
                "Segoe UI", java.awt.Font.BOLD, 14));

        btnLogout.setForeground(java.awt.Color.WHITE);

        java.awt.Color logoutColour =
                new java.awt.Color(180, 83, 83);

        btnLogout.setBackground(logoutColour);
        btnLogout.setOpaque(true);
        btnLogout.setContentAreaFilled(true);
        btnLogout.setFocusPainted(true);

        btnLogout.setBorder(
                javax.swing.BorderFactory.createLineBorder(
                        new java.awt.Color(160, 73, 73)));

        btnLogout.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR));

        // Logout hover effect
        btnLogout.addMouseListener(
                new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnLogout.setBackground(
                        new java.awt.Color(160, 73, 73));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btnLogout.setBackground(logoutColour);
            }
        });

        setLocationRelativeTo(null);
    }

    private void styleCard(javax.swing.JButton button,
                           String title,
                           String description) {

        button.setText(title);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setRolloverEnabled(true);

        button.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR));

        button.setUI(
                new javax.swing.plaf.basic.BasicButtonUI() {

            @Override
            public void paint(java.awt.Graphics g,
                              javax.swing.JComponent c) {

                java.awt.Graphics2D g2 =
                        (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                        java.awt.RenderingHints.KEY_ANTIALIASING,
                        java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

                int width = c.getWidth();
                int height = c.getHeight();

                // Background and hover colours
                if (button.getModel().isPressed()) {

                    g2.setColor(
                            new java.awt.Color(226, 232, 240));

                } else if (button.getModel().isRollover()) {

                    g2.setColor(
                            new java.awt.Color(241, 245, 249));

                } else {

                    g2.setColor(java.awt.Color.WHITE);
                }

                // Simple rectangular background
                g2.fillRoundRect(
                        0, 0, width - 1, height - 1, 4, 4);

                // Subtle border
                g2.setColor(
                        new java.awt.Color(203, 213, 225));

                g2.drawRoundRect(
                        0, 0, width - 1, height - 1, 4, 4);

                // Button title
                g2.setFont(new java.awt.Font(
                        "Segoe UI", java.awt.Font.BOLD, 16));

                g2.setColor(
                        new java.awt.Color(30, 41, 59));

                g2.drawString(
                        title, 20, height / 2 - 4);

                // Button description
                g2.setRenderingHint(
        java.awt.RenderingHints.KEY_TEXT_ANTIALIASING,
        java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

g2.setRenderingHint(
        java.awt.RenderingHints.KEY_FRACTIONALMETRICS,
        java.awt.RenderingHints.VALUE_FRACTIONALMETRICS_ON);

g2.setFont(new java.awt.Font(
        "Segoe UI", java.awt.Font.PLAIN, 13));

                g2.setColor(
                        new java.awt.Color(100, 116, 139));

                g2.drawString(
                        description, 20, height / 2 + 16);

                // Navigation arrow
                g2.setColor(
                        new java.awt.Color(71, 85, 105));

                g2.setStroke(
                        new java.awt.BasicStroke(1.8f));

                int arrowX = width - 25;
                int arrowY = height / 2;

                g2.drawLine(arrowX - 4, arrowY - 5,
                        arrowX + 1, arrowY);

                g2.drawLine(arrowX + 1, arrowY,
                        arrowX - 4, arrowY + 5);

                // Keyboard focus indicator
                if (button.hasFocus()) {
                    g2.setColor(
                            new java.awt.Color(100, 116, 139));

                    g2.drawRect(3, 3, width - 7, height - 7);
                }

                g2.dispose();
            }
        });
    }


    private void styleCard(javax.swing.JButton button,
                           String title,
                           String description,
                           String iconType) {

        button.setText(title);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setRolloverEnabled(true);

        button.setCursor(new java.awt.Cursor(
                java.awt.Cursor.HAND_CURSOR));

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {

            @Override
            public void paint(java.awt.Graphics g,
                              javax.swing.JComponent c) {

                java.awt.Graphics2D g2 =
                        (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                        java.awt.RenderingHints.KEY_ANTIALIASING,
                        java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

                int width = c.getWidth();
                int height = c.getHeight();

                // Card background and hover effect
                if (button.getModel().isPressed()) {
                    g2.setColor(new java.awt.Color(226, 232, 240));
                } else if (button.getModel().isRollover()) {
                    g2.setColor(new java.awt.Color(248, 250, 252));
                } else {
                    g2.setColor(java.awt.Color.WHITE);
                }

                g2.fillRoundRect(
                        0, 0, width - 1, height - 1, 16, 16);

                // Rounded border
                g2.setColor(new java.awt.Color(203, 213, 225));

                g2.drawRoundRect(
                        0, 0, width - 1, height - 1, 16, 16);

                // Draw icon
                drawDashboardIcon(
                        g2, iconType, 20, height / 2 - 12);

                // Main title
                g2.setFont(new java.awt.Font(
                        "Segoe UI", java.awt.Font.BOLD, 16));

                g2.setColor(new java.awt.Color(16, 24, 40));

                g2.drawString(title, 60, height / 2 - 4);

                // Description
                g2.setFont(new java.awt.Font(
                        "Segoe UI", java.awt.Font.PLAIN, 13));

                g2.setColor(new java.awt.Color(100, 116, 139));

                g2.drawString(description, 60, height / 2 + 16);

                // Right navigation arrow
                g2.setColor(new java.awt.Color(51, 65, 85));
                g2.setStroke(new java.awt.BasicStroke(2));

                int arrowX = width - 25;
                int arrowY = height / 2;

                g2.drawLine(arrowX - 4, arrowY - 5,
                        arrowX + 1, arrowY);

                g2.drawLine(arrowX + 1, arrowY,
                        arrowX - 4, arrowY + 5);

                g2.dispose();
            }
        });
    }

    private void drawDashboardIcon(java.awt.Graphics2D g2,
                                   String type,
                                   int x, int y) {

        g2.setColor(new java.awt.Color(51, 65, 85));

        g2.setStroke(new java.awt.BasicStroke(
                1.8f,
                java.awt.BasicStroke.CAP_ROUND,
                java.awt.BasicStroke.JOIN_ROUND));

        if (type.equals("calendar")) {

            // Calendar outline
            g2.drawRoundRect(x, y + 3, 23, 21, 4, 4);

            g2.drawLine(x + 6, y, x + 6, y + 6);
            g2.drawLine(x + 17, y, x + 17, y + 6);
            g2.drawLine(x, y + 10, x + 23, y + 10);

            // Calendar dates
            for (int row = 0; row < 2; row++) {
                for (int col = 0; col < 3; col++) {
                    g2.fillRect(x + 5 + col * 6,
                            y + 13 + row * 5, 2, 2);
                }
            }

        } else if (type.equals("wallet")) {

            // Wallet outline
            g2.drawRoundRect(x, y + 3, 23, 20, 5, 5);

            g2.drawRoundRect(x + 14, y + 10,
                    11, 8, 3, 3);

            g2.fillOval(x + 17, y + 13, 2, 2);

        } else if (type.equals("star")) {

            // Star outline
            int[] pointsX = {
                x + 12, x + 16, x + 24,
                x + 18, x + 20, x + 12,
                x + 4, x + 6, x, x + 8
            };

            int[] pointsY = {
                y, y + 8, y + 9,
                y + 15, y + 24, y + 19,
                y + 24, y + 15, y + 9, y + 8
            };

            g2.drawPolygon(pointsX, pointsY, 10);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblDashboard = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        btnBookClasses = new javax.swing.JButton();
        btnManagePayment = new javax.swing.JButton();
        btnInstructorRating = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("SDAMS");

        lblDashboard.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblDashboard.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDashboard.setText("STUDENT DASHBOARD");

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblWelcome.setText("Welcome, Student");

        btnBookClasses.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnBookClasses.setText("Book Classes");
        btnBookClasses.addActionListener(this::btnBookClassesActionPerformed);

        btnManagePayment.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnManagePayment.setText("Manage Payment");
        btnManagePayment.addActionListener(this::btnManagePaymentActionPerformed);

        btnInstructorRating.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnInstructorRating.setText("Instructor Rating");
        btnInstructorRating.addActionListener(this::btnInstructorRatingActionPerformed);

        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 713, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 713, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblWelcome, javax.swing.GroupLayout.PREFERRED_SIZE, 707, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnBookClasses, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnManagePayment, javax.swing.GroupLayout.DEFAULT_SIZE, 675, Short.MAX_VALUE)
                    .addComponent(btnInstructorRating, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(lblTitle)
                .addGap(18, 18, 18)
                .addComponent(lblDashboard)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblWelcome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(56, 56, 56)
                .addComponent(btnBookClasses, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnManagePayment, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnInstructorRating, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
       new sdams.gui.LoginForm().setVisible(true);
       this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnBookClassesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookClassesActionPerformed
        
if (student == null) {
    javax.swing.JOptionPane.showMessageDialog(
            this, "Please log in as a student first.");
    return;
}

new BookClassesForm(student).setVisible(true);
this.dispose();

    }//GEN-LAST:event_btnBookClassesActionPerformed

    private void btnManagePaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManagePaymentActionPerformed
        
if (student == null) {
    return;
}

new ManagePaymentForm(student).setVisible(true);

this.dispose();

    }//GEN-LAST:event_btnManagePaymentActionPerformed

    private void btnInstructorRatingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInstructorRatingActionPerformed
        
if (student == null) {
    return;
}

new InstructorRatingForm(student).setVisible(true);

this.dispose();

    }//GEN-LAST:event_btnInstructorRatingActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new StudentMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBookClasses;
    private javax.swing.JButton btnInstructorRating;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnManagePayment;
    private javax.swing.JLabel lblDashboard;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblWelcome;
    // End of variables declaration//GEN-END:variables
}
