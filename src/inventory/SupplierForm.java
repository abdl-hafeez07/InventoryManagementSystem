/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package inventory;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.awt.*;

/**
 *
 * @author Abdul Hafeez
 */
public class SupplierForm extends javax.swing.JFrame {

        private static final java.util.logging.Logger logger = java.util.logging.Logger
                        .getLogger(SupplierForm.class.getName());

        /**
         * Creates new form SupplierForm
         */
        public SupplierForm() {
                initComponents();
                loadSuppliers();
                setLocationRelativeTo(null);
                applyTheme();
        }

        private void applyTheme() {
                setTitle("Inventory — Suppliers");
                setMinimumSize(new Dimension(820, 600));

                // ── Root ─────────────────────────────────────────────────────────
                JPanel root = new JPanel(new BorderLayout());
                root.setBackground(UITheme.BG_PRIMARY);
                setContentPane(root);

                // ── Header ───────────────────────────────────────────────────────
                root.add(UITheme.buildHeader("Supplier Management", btnBack), BorderLayout.NORTH);

                // ── Centre: form + table ──────────────────────────────────────────
                JPanel centre = new JPanel(new BorderLayout(0, 0));
                centre.setBackground(UITheme.BG_PRIMARY);
                root.add(centre, BorderLayout.CENTER);

                // Form labels
                jLabel5.setText("Supplier ID");
                UITheme.styleLabel(jLabel5);
                jLabel1.setText("Supplier Name");
                UITheme.styleLabel(jLabel1);
                jLabel2.setText("Phone");
                UITheme.styleLabel(jLabel2);
                jLabel3.setText("Email");
                UITheme.styleLabel(jLabel3);
                jLabel4.setText("Address");
                UITheme.styleLabel(jLabel4);

                // Form fields
                UITheme.styleTextField(txtSupplierId);
                UITheme.styleTextField(txtSupplierName);
                UITheme.styleTextField(txtPhone);
                UITheme.styleTextField(txtEmail);
                UITheme.styleTextField(txtAddress);

                JPanel formPanel = UITheme.buildFormGrid(
                                jLabel5, txtSupplierId,
                                jLabel1, txtSupplierName,
                                jLabel2, txtPhone,
                                jLabel3, txtEmail,
                                jLabel4, txtAddress);
                formPanel.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER_COLOR),
                                BorderFactory.createEmptyBorder(20, 32, 20, 32)));
                centre.add(formPanel, BorderLayout.NORTH);

                // Table
                UITheme.styleTable(tblSuppliers);
                UITheme.styleScrollPane(jScrollPane1);
                centre.add(UITheme.buildTableSection("Supplier List", jScrollPane1), BorderLayout.CENTER);

                // ── Action bar ────────────────────────────────────────────────────
                UITheme.styleButton(btnInsert, UITheme.SUCCESS);
                UITheme.styleButton(btnUpdate, UITheme.ACCENT_PRIMARY);
                UITheme.styleButton(btnDelete, UITheme.DANGER);
                UITheme.styleButton(btnView, UITheme.ACCENT_SECONDARY);
                UITheme.styleButton(btnClear, UITheme.BG_INPUT);
                btnInsert.setText("Insert");
                btnUpdate.setText("Update");
                btnDelete.setText("Delete");
                btnView.setText("View All");
                btnClear.setText("Clear");
                root.add(UITheme.buildActionBar(btnInsert, btnUpdate, btnDelete, btnView, btnClear),
                                BorderLayout.SOUTH);

                setExtendedState(JFrame.MAXIMIZED_BOTH);
        }

        private void clearFields() {
                txtSupplierId.setText("");
                txtSupplierName.setText("");
                txtPhone.setText("");
                txtEmail.setText("");
                txtAddress.setText("");
        }

        private void loadSuppliers() {
                try {
                        Connection con = DBConnection.getConnection();
                        String sql = "SELECT * FROM suppliers";
                        PreparedStatement pst = con.prepareStatement(sql);
                        ResultSet rs = pst.executeQuery();

                        DefaultTableModel model = (DefaultTableModel) tblSuppliers.getModel();
                        model.setRowCount(0);

                        while (rs.next()) {
                                model.addRow(new Object[] {
                                                rs.getInt("supplier_id"),
                                                rs.getString("supplier_name"),
                                                rs.getString("phone"),
                                                rs.getString("email"),
                                                rs.getString("address")
                                });
                        }

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this,
                                        "Error loading suppliers: " + e.getMessage());
                }
        }

        /**
         * This method is called from within the constructor to initialize the form.
         * WARNING: Do NOT modify this code. The content of this method is always
         * regenerated by the Form Editor.
         */
        @SuppressWarnings("unchecked")
        // <editor-fold defaultstate="collapsed" desc="Generated
        // Code">//GEN-BEGIN:initComponents
        private void initComponents() {

                jLabel1 = new javax.swing.JLabel();
                jLabel2 = new javax.swing.JLabel();
                jLabel3 = new javax.swing.JLabel();
                jLabel4 = new javax.swing.JLabel();
                txtSupplierName = new javax.swing.JTextField();
                txtPhone = new javax.swing.JTextField();
                txtEmail = new javax.swing.JTextField();
                txtAddress = new javax.swing.JTextField();
                btnInsert = new javax.swing.JButton();
                btnUpdate = new javax.swing.JButton();
                btnDelete = new javax.swing.JButton();
                btnView = new javax.swing.JButton();
                btnClear = new javax.swing.JButton();
                jScrollPane1 = new javax.swing.JScrollPane();
                tblSuppliers = new javax.swing.JTable();
                jLabel5 = new javax.swing.JLabel();
                txtSupplierId = new javax.swing.JTextField();
                btnBack = new javax.swing.JButton();

                setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

                jLabel1.setText("Supplier Name");

                jLabel2.setText("Phone");

                jLabel3.setText("Email");

                jLabel4.setText("Address");

                txtEmail.addActionListener(this::txtEmailActionPerformed);

                btnInsert.setText("Insert");
                btnInsert.addActionListener(this::btnInsertActionPerformed);

                btnUpdate.setText("Update");
                btnUpdate.addActionListener(this::btnUpdateActionPerformed);

                btnDelete.setText("Delete");
                btnDelete.addActionListener(this::btnDeleteActionPerformed);

                btnView.setText("View");
                btnView.addActionListener(this::btnViewActionPerformed);

                btnClear.setText("Clear");
                btnClear.addActionListener(this::btnClearActionPerformed);

                tblSuppliers.setModel(new javax.swing.table.DefaultTableModel(
                                new Object[][] {
                                                { null, null, null, null, null },
                                                { null, null, null, null, null },
                                                { null, null, null, null, null },
                                                { null, null, null, null, null }
                                },
                                new String[] {
                                                "ID", "Supplier Name", "Phone", "Email", "Address"
                                }) {
                        boolean[] canEdit = new boolean[] {
                                        false, false, false, false, false
                        };

                        public boolean isCellEditable(int rowIndex, int columnIndex) {
                                return canEdit[columnIndex];
                        }
                });
                tblSuppliers.addMouseListener(new java.awt.event.MouseAdapter() {
                        public void mouseClicked(java.awt.event.MouseEvent evt) {
                                tblSuppliersMouseClicked(evt);
                        }
                });
                jScrollPane1.setViewportView(tblSuppliers);

                jLabel5.setText("Supplier ID");

                btnBack.setText("Back");
                btnBack.addActionListener(this::btnBackActionPerformed);

                javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
                getContentPane().setLayout(layout);
                layout.setHorizontalGroup(
                                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(layout.createSequentialGroup()
                                                                .addGap(105, 105, 105)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addComponent(btnInsert)
                                                                                                .addGap(63, 63, 63)
                                                                                                .addComponent(btnUpdate)
                                                                                                .addGap(53, 53, 53)
                                                                                                .addComponent(btnDelete))
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addGap(69, 69, 69)
                                                                                                .addComponent(btnView)
                                                                                                .addGap(57, 57, 57)
                                                                                                .addComponent(btnClear)))
                                                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                Short.MAX_VALUE))
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout
                                                                .createSequentialGroup()
                                                                .addContainerGap(50, Short.MAX_VALUE)
                                                                .addComponent(jScrollPane1,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                462,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(46, 46, 46))
                                                .addGroup(layout.createSequentialGroup()
                                                                .addContainerGap()
                                                                .addComponent(btnBack)
                                                                .addGap(50, 50, 50)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                .addComponent(jLabel3,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                37,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addComponent(jLabel4,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                54,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                .addGap(126, 126, 126)
                                                                                                .addComponent(txtAddress,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                109,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                                                false)
                                                                                                                .addComponent(jLabel5,
                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                Short.MAX_VALUE)
                                                                                                                .addComponent(jLabel1,
                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                Short.MAX_VALUE)
                                                                                                                .addComponent(jLabel2,
                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                37,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                                .addGap(101, 101, 101)
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING,
                                                                                                                                false)
                                                                                                                .addComponent(txtPhone)
                                                                                                                .addComponent(txtEmail)
                                                                                                                .addComponent(txtSupplierName)
                                                                                                                .addComponent(txtSupplierId,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                109,
                                                                                                                                Short.MAX_VALUE))))
                                                                .addGap(0, 0, Short.MAX_VALUE)));
                layout.setVerticalGroup(
                                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(layout.createSequentialGroup()
                                                                .addContainerGap()
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(txtSupplierId,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addComponent(jLabel5)
                                                                                .addComponent(btnBack))
                                                                .addGap(18, 18, 18)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.TRAILING)
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.TRAILING)
                                                                                                                .addComponent(txtSupplierName,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                .addComponent(jLabel1))
                                                                                                .addGap(22, 22, 22)
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                                                .addComponent(jLabel2,
                                                                                                                                javax.swing.GroupLayout.Alignment.TRAILING)
                                                                                                                .addComponent(txtPhone,
                                                                                                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                                .addGap(27, 27, 27)
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                                                .addComponent(jLabel3)
                                                                                                                .addComponent(txtEmail,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                                .addGap(48, 48, 48))
                                                                                .addGroup(layout.createParallelGroup(
                                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                                .addComponent(txtAddress,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                .addComponent(jLabel4)))
                                                                .addGap(34, 34, 34)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(btnInsert)
                                                                                .addComponent(btnUpdate)
                                                                                .addComponent(btnDelete))
                                                                .addGap(18, 18, 18)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(btnView)
                                                                                .addComponent(btnClear))
                                                                .addGap(18, 18, 18)
                                                                .addComponent(jScrollPane1,
                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                214, Short.MAX_VALUE)
                                                                .addGap(21, 21, 21)));

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnInsertActionPerformed
                // TODO add your handling code here:
                try {

                    if (txtSupplierId.getText().trim().isEmpty() ||
                        txtSupplierName.getText().trim().isEmpty() ||
                        txtPhone.getText().trim().isEmpty() ||
                        txtEmail.getText().trim().isEmpty() ||
                        txtAddress.getText().trim().isEmpty()) {

                        JOptionPane.showMessageDialog(this,
                                "All fields are required!",
                                "Input Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    int id = Integer.parseInt(txtSupplierId.getText().trim());

                    Connection con = DBConnection.getConnection();

                    // 🔎 Check duplicate first
                    String checkSql = "SELECT supplier_id FROM suppliers WHERE supplier_id=?";
                    PreparedStatement checkPst = con.prepareStatement(checkSql);
                    checkPst.setInt(1, id);
                    ResultSet rs = checkPst.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(this,
                                "Supplier ID already exists!\nUse Update instead of Insert.",
                                "Duplicate Entry",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    String sql = "INSERT INTO suppliers VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement pst = con.prepareStatement(sql);

                    pst.setInt(1, id);
                    pst.setString(2, txtSupplierName.getText().trim());
                    pst.setString(3, txtPhone.getText().trim());
                    pst.setString(4, txtEmail.getText().trim());
                    pst.setString(5, txtAddress.getText().trim());

                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(this,
                            "Supplier Inserted Successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                    clearFields();
                    loadSuppliers();

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this,
                            "Error: " + e.getMessage(),
                            "Database Error",
                            JOptionPane.ERROR_MESSAGE);
                }

        }// GEN-LAST:event_btnInsertActionPerformed

        private void btnViewActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnViewActionPerformed
                try {
                        java.sql.Connection con = DBConnection.getConnection();

                        String sql = "SELECT * FROM suppliers";
                        java.sql.PreparedStatement pst = con.prepareStatement(sql);
                        java.sql.ResultSet rs = pst.executeQuery();

                        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblSuppliers
                                        .getModel();

                        model.setRowCount(0);

                        while (rs.next()) {
                                Object[] row = {
                                                rs.getInt("supplier_id"),
                                                rs.getString("supplier_name"),
                                                rs.getString("phone"),
                                                rs.getString("email"),
                                                rs.getString("address")
                                };
                                model.addRow(row);
                        }

                } catch (Exception e) {
                        e.printStackTrace();
                }
        }// GEN-LAST:event_btnViewActionPerformed

        private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_txtEmailActionPerformed
                // TODO add your handling code here:
        }// GEN-LAST:event_txtEmailActionPerformed

        private void tblSuppliersMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_tblSuppliersMouseClicked
                int row = tblSuppliers.getSelectedRow();

                if (row >= 0) {
                        txtSupplierId.setText(
                                        tblSuppliers.getValueAt(row, 0).toString());
                        txtSupplierName.setText(
                                        tblSuppliers.getValueAt(row, 1).toString());
                        txtPhone.setText(
                                        tblSuppliers.getValueAt(row, 2).toString());
                        txtEmail.setText(
                                        tblSuppliers.getValueAt(row, 3).toString());
                        txtAddress.setText(
                                        tblSuppliers.getValueAt(row, 4).toString());
                }
        }// GEN-LAST:event_tblSuppliersMouseClicked

        private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnUpdateActionPerformed
                try {

                        if (txtSupplierId.getText().isEmpty()) {
                                JOptionPane.showMessageDialog(this,
                                                "Please select a supplier first!");
                                return;
                        }

                        int id = Integer.parseInt(txtSupplierId.getText());

                        Connection con = DBConnection.getConnection();

                        String sql = "UPDATE suppliers SET supplier_name=?, phone=?, email=?, address=? WHERE supplier_id=?";
                        PreparedStatement pst = con.prepareStatement(sql);

                        pst.setString(1, txtSupplierName.getText());
                        pst.setString(2, txtPhone.getText());
                        pst.setString(3, txtEmail.getText());
                        pst.setString(4, txtAddress.getText());
                        pst.setInt(5, id);

                        int rows = pst.executeUpdate();

                        if (rows > 0) {
                                JOptionPane.showMessageDialog(this,
                                                "Supplier Updated Successfully");
                        } else {
                                JOptionPane.showMessageDialog(this,
                                                "Supplier Not Found!");
                        }

                        clearFields();
                        loadSuppliers();

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this,
                                        "Update Error: " + e.getMessage());
                }
        }// GEN-LAST:event_btnUpdateActionPerformed

        private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnDeleteActionPerformed
                try {

                        if (txtSupplierId.getText().isEmpty()) {
                                JOptionPane.showMessageDialog(this,
                                                "Please select a supplier to delete!");
                                return;
                        }

                        int confirm = JOptionPane.showConfirmDialog(this,
                                        "Are you sure to delete?",
                                        "Confirm Delete",
                                        JOptionPane.YES_NO_OPTION);

                        if (confirm != JOptionPane.YES_OPTION)
                                return;

                        int id = Integer.parseInt(txtSupplierId.getText());

                        Connection con = DBConnection.getConnection();

                        String sql = "DELETE FROM suppliers WHERE supplier_id=?";
                        PreparedStatement pst = con.prepareStatement(sql);
                        pst.setInt(1, id);

                        int rows = pst.executeUpdate();

                        if (rows > 0) {
                                JOptionPane.showMessageDialog(this,
                                                "Supplier Deleted Successfully");
                        } else {
                                JOptionPane.showMessageDialog(this,
                                                "Supplier Not Found!");
                        }

                        clearFields();
                        loadSuppliers();

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this,
                                        "Delete Error: " + e.getMessage());
                }
        }// GEN-LAST:event_btnDeleteActionPerformed

        private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnClearActionPerformed
                txtSupplierId.setText("");
                txtSupplierName.setText("");
                txtPhone.setText("");
                txtEmail.setText("");
                txtAddress.setText("");
        }// GEN-LAST:event_btnClearActionPerformed

        private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnBackActionPerformed
                Dashboard dashboard = new Dashboard();
                dashboard.setLocationRelativeTo(null); // center screen
                dashboard.setVisible(true);

                this.dispose(); // close current page
        }// GEN-LAST:event_btnBackActionPerformed

        /**
         * @param args the command line arguments
         */
        public static void main(String args[]) {
                /* Set the Nimbus look and feel */
                // <editor-fold defaultstate="collapsed" desc=" Look and feel setting code
                // (optional) ">
                /*
                 * If Nimbus (introduced in Java SE 6) is not available, stay with the default
                 * look and feel.
                 * For details see
                 * http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
                 */
                try {
                        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager
                                        .getInstalledLookAndFeels()) {
                                if ("Nimbus".equals(info.getName())) {
                                        javax.swing.UIManager.setLookAndFeel(info.getClassName());
                                        break;
                                }
                        }
                } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
                        logger.log(java.util.logging.Level.SEVERE, null, ex);
                }
                // </editor-fold>

                /* Create and display the form */
                java.awt.EventQueue.invokeLater(() -> new SupplierForm().setVisible(true));
        }

        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton btnBack;
        private javax.swing.JButton btnClear;
        private javax.swing.JButton btnDelete;
        private javax.swing.JButton btnInsert;
        private javax.swing.JButton btnUpdate;
        private javax.swing.JButton btnView;
        private javax.swing.JLabel jLabel1;
        private javax.swing.JLabel jLabel2;
        private javax.swing.JLabel jLabel3;
        private javax.swing.JLabel jLabel4;
        private javax.swing.JLabel jLabel5;
        private javax.swing.JScrollPane jScrollPane1;
        private javax.swing.JTable tblSuppliers;
        private javax.swing.JTextField txtAddress;
        private javax.swing.JTextField txtEmail;
        private javax.swing.JTextField txtPhone;
        private javax.swing.JTextField txtSupplierId;
        private javax.swing.JTextField txtSupplierName;
        // End of variables declaration//GEN-END:variables
}
