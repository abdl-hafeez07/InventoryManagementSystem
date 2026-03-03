/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package inventory;

import javax.swing.*;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 *
 * @author Abdul Hafeez
 */
public class CustomerForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger
            .getLogger(CustomerForm.class.getName());

    /**
     * Creates new form CustomerForm
     */
    public CustomerForm() {
        initComponents();
        loadCustomers();
        setLocationRelativeTo(null);
        applyTheme();
    }

    private void applyTheme() {
        setTitle("Inventory — Customers");
        setMinimumSize(new Dimension(820, 600));

        // ── Root ─────────────────────────────────────────────────────────
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        // ── Header ───────────────────────────────────────────────────────
        root.add(UITheme.buildHeader("Customer Management", btnBack), BorderLayout.NORTH);

        // ── Centre: form + table ──────────────────────────────────────────
        JPanel centre = new JPanel(new BorderLayout(0, 0));
        centre.setBackground(UITheme.BG_PRIMARY);
        root.add(centre, BorderLayout.CENTER);

        // Form labels
        jLabel1.setText("Customer ID");
        UITheme.styleLabel(jLabel1);
        jLabel2.setText("Customer Name");
        UITheme.styleLabel(jLabel2);
        jLabel3.setText("Phone");
        UITheme.styleLabel(jLabel3);
        jLabel4.setText("Email");
        UITheme.styleLabel(jLabel4);
        jLabel5.setText("Address");
        UITheme.styleLabel(jLabel5);

        // Form fields
        UITheme.styleTextField(txtCustomerId);
        UITheme.styleTextField(txtCustomerName);
        UITheme.styleTextField(txtPhone);
        UITheme.styleTextField(txtEmail);
        UITheme.styleTextField(txtAddress);

        JPanel formPanel = UITheme.buildFormGrid(
                jLabel1, txtCustomerId,
                jLabel2, txtCustomerName,
                jLabel3, txtPhone,
                jLabel4, txtEmail,
                jLabel5, txtAddress);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER_COLOR),
                BorderFactory.createEmptyBorder(20, 32, 20, 32)));
        centre.add(formPanel, BorderLayout.NORTH);

        // Table
        UITheme.styleTable(tblCustomers);
        UITheme.styleScrollPane(jScrollPane1);
        centre.add(UITheme.buildTableSection("Customer List", jScrollPane1), BorderLayout.CENTER);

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
        root.add(UITheme.buildActionBar(btnInsert, btnUpdate, btnDelete, btnView, btnClear), BorderLayout.SOUTH);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void loadCustomers() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM customers ORDER BY customer_id";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tblCustomers.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[] {
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading customers",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {

        txtCustomerId.setText("");
        txtCustomerName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtAddress.setText("");

        tblCustomers.clearSelection();

        btnInsert.setEnabled(true);
        btnUpdate.setEnabled(true);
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
        jLabel5 = new javax.swing.JLabel();
        txtCustomerId = new javax.swing.JTextField();
        txtCustomerName = new javax.swing.JTextField();
        txtPhone = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtAddress = new javax.swing.JTextField();
        btnInsert = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnView = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCustomers = new javax.swing.JTable();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Customer ID");

        jLabel2.setText("Customer Name");

        jLabel3.setText("Phone");

        jLabel4.setText("Email");

        jLabel5.setText("Address");

        txtAddress.addActionListener(this::txtAddressActionPerformed);

        btnInsert.setText("INSERT");
        btnInsert.addActionListener(this::btnInsertActionPerformed);

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnView.setText("VIEW");
        btnView.addActionListener(this::btnViewActionPerformed);

        btnClear.setText("CLEAR");
        btnClear.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnClearMouseClicked(evt);
            }
        });
        btnClear.addActionListener(this::btnClearActionPerformed);

        jScrollPane1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jScrollPane1MouseClicked(evt);
            }
        });

        tblCustomers.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {
                        { null, null, null, null, null },
                        { null, null, null, null, null },
                        { null, null, null, null, null },
                        { null, null, null, null, null }
                },
                new String[] {
                        "ID", "Name", "Phone", "Email", "Address"
                }) {
            boolean[] canEdit = new boolean[] {
                    false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        tblCustomers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCustomersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblCustomers);

        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(163, 163, 163)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                79, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                75, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(54, 54, 54)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING,
                                                                false)
                                                        .addComponent(txtCustomerId)
                                                        .addComponent(txtCustomerName)
                                                        .addComponent(txtPhone)
                                                        .addComponent(txtEmail)
                                                        .addComponent(txtAddress, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                98, Short.MAX_VALUE))
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGap(75, 75, 75)
                                                                .addGroup(layout.createParallelGroup(
                                                                        javax.swing.GroupLayout.Alignment.TRAILING)
                                                                        .addComponent(btnInsert)
                                                                        .addComponent(btnDelete))
                                                                .addGap(50, 50, 50)
                                                                .addGroup(layout.createParallelGroup(
                                                                        javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(btnUpdate)
                                                                        .addComponent(btnView)))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGap(140, 140, 140)
                                                                .addComponent(btnClear))))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(152, 152, 152)
                                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 565,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(15, 15, 15)
                                                .addComponent(btnBack)))
                                .addContainerGap(130, Short.MAX_VALUE)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(9, 9, 9)
                                .addComponent(btnBack)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(txtCustomerId, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnInsert)
                                        .addComponent(btnUpdate))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(25, 25, 25)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(jLabel2)
                                                        .addComponent(txtCustomerName,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(42, 42, 42)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(btnDelete)
                                                        .addComponent(btnView))))
                                .addGap(9, 9, 9)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(26, 26, 26)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(jLabel4)
                                                        .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(18, 18, 18)
                                                .addComponent(btnClear)))
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel5)
                                        .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 228,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap()));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtAddressActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_txtAddressActionPerformed
        // TODO add your handling code here:
    }// GEN-LAST:event_txtAddressActionPerformed

    private void jScrollPane1MouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_jScrollPane1MouseClicked
        int row = tblCustomers.getSelectedRow();

        txtCustomerId.setText(tblCustomers.getValueAt(row, 0).toString());
        txtCustomerName.setText(tblCustomers.getValueAt(row, 1).toString());
        txtPhone.setText(tblCustomers.getValueAt(row, 2).toString());
        txtEmail.setText(tblCustomers.getValueAt(row, 3).toString());
        txtAddress.setText(tblCustomers.getValueAt(row, 4).toString());

    }// GEN-LAST:event_jScrollPane1MouseClicked

    private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnInsertActionPerformed
        try {

            if (txtCustomerId.getText().trim().isEmpty() ||
                txtCustomerName.getText().trim().isEmpty() ||
                txtPhone.getText().trim().isEmpty() ||
                txtEmail.getText().trim().isEmpty() ||
                txtAddress.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "All fields are required!",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int id = Integer.parseInt(txtCustomerId.getText().trim());

            Connection con = DBConnection.getConnection();

            String checkSql = "SELECT customer_id FROM customers WHERE customer_id=?";
            PreparedStatement checkPst = con.prepareStatement(checkSql);
            checkPst.setInt(1, id);
            ResultSet rs = checkPst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this,
                        "Customer ID already exists!\nUse Update instead.",
                        "Duplicate Entry",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            String sql = "INSERT INTO customers VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);
            pst.setString(2, txtCustomerName.getText().trim());
            pst.setString(3, txtPhone.getText().trim());
            pst.setString(4, txtEmail.getText().trim());
            pst.setString(5, txtAddress.getText().trim());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Customer Inserted Successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            clearFields();
            loadCustomers();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnInsertActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnUpdateActionPerformed
        try {

            if (txtCustomerId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Enter Customer ID to delete!",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this customer?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION)
                return;

            int id = Integer.parseInt(txtCustomerId.getText().trim());

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM customers WHERE customer_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Customer Deleted Successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            clearFields();
            loadCustomers();

        } catch (SQLException e) {

            if (e.getErrorCode() == 2292) {

                JOptionPane.showMessageDialog(this,
                        "Cannot delete this customer!\nCustomer has existing orders.",
                        "Delete Not Allowed",
                        JOptionPane.ERROR_MESSAGE);

            } else {

                JOptionPane.showMessageDialog(this,
                        "Database Error: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnDeleteActionPerformed
        try {

            if (txtCustomerId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Enter Customer ID to delete!",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this customer?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION)
                return;

            int id = Integer.parseInt(txtCustomerId.getText().trim());

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM customers WHERE customer_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            if (rows == 0) {
                JOptionPane.showMessageDialog(this,
                        "Customer ID not found!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(this,
                    "Customer Deleted Successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            clearFields();
            loadCustomers();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnDeleteActionPerformed

    private void btnViewActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnViewActionPerformed
        try {
            java.sql.Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM customers";
            java.sql.PreparedStatement pst = con.prepareStatement(sql);
            java.sql.ResultSet rs = pst.executeQuery();

            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblCustomers.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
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

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnClearActionPerformed
        txtCustomerId.setText("");
        txtCustomerName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
    }// GEN-LAST:event_btnClearActionPerformed

    private void btnClearMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_btnClearMouseClicked

    }// GEN-LAST:event_btnClearMouseClicked

    private void tblCustomersMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_tblCustomersMouseClicked
        int row = tblCustomers.getSelectedRow();

        if (row != -1) {

            DefaultTableModel model = (DefaultTableModel) tblCustomers.getModel();

            txtCustomerId.setText(model.getValueAt(row, 0).toString());
            txtCustomerName.setText(model.getValueAt(row, 1).toString());
            txtPhone.setText(model.getValueAt(row, 2).toString());
            txtEmail.setText(model.getValueAt(row, 3).toString());
            txtAddress.setText(model.getValueAt(row, 4).toString());
        }
    }// GEN-LAST:event_tblCustomersMouseClicked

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
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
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
        java.awt.EventQueue.invokeLater(() -> new CustomerForm().setVisible(true));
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
    private javax.swing.JTable tblCustomers;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtCustomerId;
    private javax.swing.JTextField txtCustomerName;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtPhone;
    // End of variables declaration//GEN-END:variables
}
