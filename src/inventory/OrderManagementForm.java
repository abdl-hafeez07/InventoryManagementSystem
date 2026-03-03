/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package inventory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 *
 * @author Abdul Hafeez
 */
public class OrderManagementForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger
            .getLogger(OrderManagementForm.class.getName());

    /**
     * Creates new form OrderManagementForm
     */
    public OrderManagementForm() {
        initComponents();
        loadOrders();
        setLocationRelativeTo(null);
        applyTheme();
    }

    private void applyTheme() {
        setTitle("Inventory — Order Management");
        setMinimumSize(new Dimension(820, 680));

        // ── Root ─────────────────────────────────────────────────────────
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        // ── North: header + search bar stacked ───────────────────────────
        JPanel northWrapper = new JPanel(new BorderLayout());
        northWrapper.setOpaque(false);

        // Header bar
        northWrapper.add(UITheme.buildHeader("Order Management", jButton1), BorderLayout.NORTH);

        // Search bar
        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 10));
        searchBar.setBackground(UITheme.BG_HEADER);
        searchBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER_COLOR));

        jLabel1.setText("Order ID");
        UITheme.styleLabel(jLabel1);
        UITheme.styleTextField(txtSearchOrderId);
        txtSearchOrderId.setPreferredSize(new Dimension(140, 34));

        UITheme.styleButton(btnSearch, UITheme.ACCENT_PRIMARY);
        UITheme.styleButton(btnViewAll, UITheme.ACCENT_SECONDARY);
        UITheme.styleButton(btnClear, UITheme.BG_INPUT);
        btnSearch.setText("Search");
        btnViewAll.setText("View All");
        btnClear.setText("Clear");

        searchBar.add(jLabel1);
        searchBar.add(txtSearchOrderId);
        searchBar.add(btnSearch);
        searchBar.add(btnViewAll);
        searchBar.add(btnClear);
        northWrapper.add(searchBar, BorderLayout.CENTER);
        root.add(northWrapper, BorderLayout.NORTH);

        // ── Centre: stacked tables (50/50) ────────────────────────────────
        JPanel centre = new JPanel(new GridLayout(2, 1, 0, 10));
        centre.setBackground(UITheme.BG_PRIMARY);
        centre.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        root.add(centre, BorderLayout.CENTER);

        UITheme.styleTable(tblOrders);
        UITheme.styleScrollPane(jScrollPane1);
        jLabel2.setText("Order Summary");
        UITheme.styleLabelTitle(jLabel2);
        centre.add(UITheme.buildTableSection("Order Summary", jScrollPane1));

        UITheme.styleTable(tblOrderItems);
        UITheme.styleScrollPane(jScrollPane2);
        jLabel3.setText("Order Details");
        UITheme.styleLabelTitle(jLabel3);
        centre.add(UITheme.buildTableSection("Order Details", jScrollPane2));

        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void loadOrderDetails(int orderId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT p.product_name, oi.quantity, oi.price, " +
                    "(oi.quantity * oi.price) AS subtotal " +
                    "FROM order_items oi " +
                    "JOIN products1 p ON oi.product_id = p.product_id " +
                    "WHERE oi.order_id = ?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, orderId);

            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tblOrderItems.getModel();

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[] {
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getDouble("subtotal")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadOrders() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT o.order_id, c.customer_name, o.total_amount, o.order_date " +
                    "FROM orders1 o " +
                    "JOIN customers c ON o.customer_id = c.customer_id " +
                    "ORDER BY o.order_id DESC";

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tblOrders.getModel();

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[] {
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getDouble("total_amount"),
                        rs.getDate("order_date")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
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
        txtSearchOrderId = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblOrders = new javax.swing.JTable();
        btnViewAll = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblOrderItems = new javax.swing.JTable();
        btnClear = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Order ID");

        txtSearchOrderId.addActionListener(this::txtSearchOrderIdActionPerformed);

        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        jScrollPane1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jScrollPane1MouseClicked(evt);
            }
        });

        tblOrders.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {

                },
                new String[] {
                        "Order ID", "Customer", "Total", "Order Date"
                }) {
            boolean[] canEdit = new boolean[] {
                    false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        tblOrders.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblOrdersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblOrders);

        btnViewAll.setText("View All");
        btnViewAll.addActionListener(this::btnViewAllActionPerformed);

        jLabel2.setText("Order Summary");

        jLabel3.setText("Order Details");

        tblOrderItems.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {

                },
                new String[] {
                        "Product", "Quantity", "Price", "Subtotal"
                }) {
            boolean[] canEdit = new boolean[] {
                    false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblOrderItems);

        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);

        jButton1.setText("Back");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(208, 208, 208)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 97,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 86,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(213, 213, 213))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(31, 31, 31)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jButton1)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 440,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 440,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel1)
                                                .addGap(26, 26, 26)
                                                .addComponent(txtSearchOrderId, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                        71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnSearch)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(btnViewAll)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(btnClear)))
                                .addContainerGap(51, Short.MAX_VALUE)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addComponent(jButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50,
                                        Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(txtSearchOrderId, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnSearch)
                                        .addComponent(btnViewAll)
                                        .addComponent(btnClear))
                                .addGap(29, 29, 29)
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 168,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(jLabel3)
                                .addGap(29, 29, 29)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 176,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap()));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearchOrderIdActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_txtSearchOrderIdActionPerformed

    }// GEN-LAST:event_txtSearchOrderIdActionPerformed

    private void btnViewAllActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnViewAllActionPerformed
        loadOrders();

        DefaultTableModel model = (DefaultTableModel) tblOrderItems.getModel();

        model.setRowCount(0);
    }// GEN-LAST:event_btnViewAllActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnSearchActionPerformed
        if (txtSearchOrderId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Order ID");
            return;
        }

        try {

            int orderId = Integer.parseInt(txtSearchOrderId.getText().trim());

            Connection con = DBConnection.getConnection();

            String sql = "SELECT o.order_id, c.customer_name, o.total_amount, o.order_date " +
                    "FROM orders1 o " +
                    "JOIN customers c ON o.customer_id = c.customer_id " +
                    "WHERE o.order_id = ?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, orderId);

            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) tblOrders.getModel();

            model.setRowCount(0);

            if (rs.next()) {
                model.addRow(new Object[] {
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getDouble("total_amount"),
                        rs.getDate("order_date")
                });

                loadOrderDetails(orderId);

            } else {
                JOptionPane.showMessageDialog(this, "Order not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }// GEN-LAST:event_btnSearchActionPerformed

    private void jScrollPane1MouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_jScrollPane1MouseClicked
        // TODO add your handling code here:
    }// GEN-LAST:event_jScrollPane1MouseClicked

    private void tblOrdersMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_tblOrdersMouseClicked
        int selectedRow = tblOrders.getSelectedRow();

        if (selectedRow != -1) {

            int orderId = Integer.parseInt(
                    tblOrders.getValueAt(selectedRow, 0).toString());

            loadOrderDetails(orderId);
        }
    }// GEN-LAST:event_tblOrdersMouseClicked

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnClearActionPerformed
        // Clear search field
        txtSearchOrderId.setText("");

        // Clear Orders table
        DefaultTableModel ordersModel = (DefaultTableModel) tblOrders.getModel();
        ordersModel.setRowCount(0);

        // Clear Order Details table
        DefaultTableModel detailsModel = (DefaultTableModel) tblOrderItems.getModel();
        detailsModel.setRowCount(0);
    }// GEN-LAST:event_btnClearActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton1ActionPerformed
        Dashboard dashboard = new Dashboard();
        dashboard.setLocationRelativeTo(null); // center screen
        dashboard.setVisible(true);

        this.dispose(); // close current page
    }// GEN-LAST:event_jButton1ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new OrderManagementForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnViewAll;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblOrderItems;
    private javax.swing.JTable tblOrders;
    private javax.swing.JTextField txtSearchOrderId;
    // End of variables declaration//GEN-END:variables
}
