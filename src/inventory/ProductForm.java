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
public class ProductForm extends javax.swing.JFrame {

        private static final java.util.logging.Logger logger = java.util.logging.Logger
                        .getLogger(ProductForm.class.getName());

        /**
         * Creates new form ProductForm
         */
        public ProductForm() {
                initComponents();
                setLocationRelativeTo(null);
                loadSuppliers();
                loadProducts();
                applyTheme();
        }

        private void applyTheme() {
                setTitle("Inventory — Products");
                setMinimumSize(new Dimension(860, 620));

                // ── Root ─────────────────────────────────────────────────────────
                JPanel root = new JPanel(new BorderLayout());
                root.setBackground(UITheme.BG_PRIMARY);
                setContentPane(root);

                // ── Header ───────────────────────────────────────────────────────
                root.add(UITheme.buildHeader("Product Management", btnBack), BorderLayout.NORTH);

                // ── Centre: form panel (top) + table (bottom) ────────────────────
                JPanel centre = new JPanel(new BorderLayout(0, 0));
                centre.setBackground(UITheme.BG_PRIMARY);
                root.add(centre, BorderLayout.CENTER);

                // Form labels
                jLabel6.setText("Product ID");
                UITheme.styleLabel(jLabel6);
                jLabel1.setText("Product Name");
                UITheme.styleLabel(jLabel1);
                jLabel2.setText("Category");
                UITheme.styleLabel(jLabel2);
                jLabel3.setText("Price");
                UITheme.styleLabel(jLabel3);
                jLabel4.setText("Stock Quantity");
                UITheme.styleLabel(jLabel4);
                jLabel5.setText("Supplier");
                UITheme.styleLabel(jLabel5);

                // Form fields
                UITheme.styleTextField(txtProductId);
                UITheme.styleTextField(txtProductName);
                UITheme.styleTextField(txtCategory);
                UITheme.styleTextField(txtPrice);
                UITheme.styleTextField(txtStock);
                UITheme.styleComboBox(cmbSupplier);

                JPanel formPanel = UITheme.buildFormGrid(
                                jLabel6, txtProductId,
                                jLabel1, txtProductName,
                                jLabel2, txtCategory,
                                jLabel3, txtPrice,
                                jLabel4, txtStock,
                                jLabel5, cmbSupplier);
                formPanel.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER_COLOR),
                                BorderFactory.createEmptyBorder(20, 32, 20, 32)));
                centre.add(formPanel, BorderLayout.NORTH);

                // Table
                UITheme.styleTable(tblProducts);
                UITheme.styleScrollPane(jScrollPane1);
                centre.add(UITheme.buildTableSection("Product List", jScrollPane1), BorderLayout.CENTER);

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
                txtProductId.setText("");
                txtProductName.setText("");
                txtCategory.setText("");
                txtPrice.setText("");
                txtStock.setText("");
                cmbSupplier.setSelectedIndex(0); // reset combo
        }

        private void loadProducts() {

                try {

                        Connection con = DBConnection.getConnection();

                        String sql = "SELECT p.product_id, p.product_name, p.category, " +
                                        "p.price, p.stock_quantity, s.supplier_name " +
                                        "FROM products1 p " +
                                        "JOIN suppliers s ON p.supplier_id = s.supplier_id";

                        PreparedStatement pst = con.prepareStatement(sql);
                        ResultSet rs = pst.executeQuery();

                        DefaultTableModel model = (DefaultTableModel) tblProducts.getModel();

                        model.setRowCount(0); // Clear table first

                        while (rs.next()) {

                                model.addRow(new Object[] {
                                                rs.getInt("product_id"),
                                                rs.getString("product_name"),
                                                rs.getString("category"),
                                                rs.getDouble("price"),
                                                rs.getInt("stock_quantity"),
                                                rs.getString("supplier_name")
                                });
                        }

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this,
                                        "Error loading products: " + e.getMessage(),
                                        "Database Error",
                                        JOptionPane.ERROR_MESSAGE);
                }
        }

        private void loadSuppliers() {
                try {
                        java.sql.Connection con = DBConnection.getConnection();
                        String sql = "SELECT supplier_id, supplier_name FROM suppliers";
                        java.sql.PreparedStatement pst = con.prepareStatement(sql);
                        java.sql.ResultSet rs = pst.executeQuery();

                        cmbSupplier.removeAllItems();

                        while (rs.next()) {
                                cmbSupplier.addItem(rs.getInt("supplier_id") + " - " + rs.getString("supplier_name"));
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
                jLabel2 = new javax.swing.JLabel();
                jLabel3 = new javax.swing.JLabel();
                jLabel4 = new javax.swing.JLabel();
                jLabel5 = new javax.swing.JLabel();
                txtProductName = new javax.swing.JTextField();
                txtCategory = new javax.swing.JTextField();
                txtPrice = new javax.swing.JTextField();
                txtStock = new javax.swing.JTextField();
                cmbSupplier = new javax.swing.JComboBox<>();
                btnInsert = new javax.swing.JButton();
                btnUpdate = new javax.swing.JButton();
                btnDelete = new javax.swing.JButton();
                btnView = new javax.swing.JButton();
                btnClear = new javax.swing.JButton();
                jScrollPane1 = new javax.swing.JScrollPane();
                tblProducts = new javax.swing.JTable();
                jLabel6 = new javax.swing.JLabel();
                txtProductId = new javax.swing.JTextField();
                btnBack = new javax.swing.JButton();

                setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

                jLabel1.setText("Product Name");

                jLabel2.setText("Category");

                jLabel3.setText("Price");

                jLabel4.setText("Stock Quantity");

                jLabel5.setText("Supplier");

                txtProductName.addActionListener(this::txtProductNameActionPerformed);

                cmbSupplier.setModel(
                                new javax.swing.DefaultComboBoxModel<>(
                                                new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
                cmbSupplier.addActionListener(this::cmbSupplierActionPerformed);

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

                tblProducts.setModel(new javax.swing.table.DefaultTableModel(
                                new Object[][] {
                                                { null, null, null, null, null, null },
                                                { null, null, null, null, null, null },
                                                { null, null, null, null, null, null },
                                                { null, null, null, null, null, null }
                                },
                                new String[] {
                                                "ID", "Product Name", "Category", "Price", "Stock", "Supplier"
                                }) {
                        boolean[] canEdit = new boolean[] {
                                        false, false, false, false, false, false
                        };

                        public boolean isCellEditable(int rowIndex, int columnIndex) {
                                return canEdit[columnIndex];
                        }
                });
                tblProducts.addMouseListener(new java.awt.event.MouseAdapter() {
                        public void mouseClicked(java.awt.event.MouseEvent evt) {
                                tblProductsMouseClicked(evt);
                        }
                });
                jScrollPane1.setViewportView(tblProducts);

                jLabel6.setText("Product ID");

                btnBack.setText("Back");
                btnBack.addActionListener(this::btnBackActionPerformed);

                javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
                getContentPane().setLayout(layout);
                layout.setHorizontalGroup(
                                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(layout.createSequentialGroup()
                                                                .addGap(122, 122, 122)
                                                                .addComponent(jScrollPane1,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                562,
                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(0, 125, Short.MAX_VALUE))
                                                .addGroup(layout.createSequentialGroup()
                                                                .addGap(15, 15, 15)
                                                                .addComponent(btnBack)
                                                                .addGap(48, 48, 48)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addComponent(jLabel6,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                69,
                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                .addGap(0, 0, Short.MAX_VALUE))
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING,
                                                                                                                                false)
                                                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                                                .addComponent(jLabel5,
                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                52,
                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                .addPreferredGap(
                                                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                Short.MAX_VALUE)
                                                                                                                                .addComponent(cmbSupplier,
                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                116,
                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                                                layout
                                                                                                                                                .createSequentialGroup()
                                                                                                                                                .addComponent(jLabel3,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                37,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                                .addPreferredGap(
                                                                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                Short.MAX_VALUE)
                                                                                                                                                .addComponent(txtPrice,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                116,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                                                layout
                                                                                                                                                .createSequentialGroup()
                                                                                                                                                .addComponent(jLabel2,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                57,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                                .addPreferredGap(
                                                                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                Short.MAX_VALUE)
                                                                                                                                                .addComponent(txtCategory,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                118,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                                                layout
                                                                                                                                                .createSequentialGroup()
                                                                                                                                                .addGroup(layout.createParallelGroup(
                                                                                                                                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                                                                                false)
                                                                                                                                                                .addComponent(jLabel4,
                                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                                84,
                                                                                                                                                                                Short.MAX_VALUE)
                                                                                                                                                                .addComponent(jLabel1,
                                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                                Short.MAX_VALUE))
                                                                                                                                                .addGroup(layout.createParallelGroup(
                                                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING,
                                                                                                                                                                false)
                                                                                                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                                                                                                .addGap(69, 69, 69)
                                                                                                                                                                                .addComponent(txtStock,
                                                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                                                116,
                                                                                                                                                                                                Short.MAX_VALUE))
                                                                                                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                                                                                                .addGap(67, 67, 67)
                                                                                                                                                                                .addGroup(layout.createParallelGroup(
                                                                                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING,
                                                                                                                                                                                                false)
                                                                                                                                                                                                .addComponent(txtProductId,
                                                                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                                                                118,
                                                                                                                                                                                                                Short.MAX_VALUE)
                                                                                                                                                                                                .addComponent(
                                                                                                                                                                                                                txtProductName))))))
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                                                .addGap(114, 114,
                                                                                                                                                114)
                                                                                                                                .addGroup(layout.createParallelGroup(
                                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING,
                                                                                                                                                false)
                                                                                                                                                .addComponent(btnInsert,
                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                Short.MAX_VALUE)
                                                                                                                                                .addComponent(btnDelete,
                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                Short.MAX_VALUE))
                                                                                                                                .addPreferredGap(
                                                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                Short.MAX_VALUE)
                                                                                                                                .addGroup(layout.createParallelGroup(
                                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                                                                                .addComponent(btnUpdate,
                                                                                                                                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                72,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                                                                .addComponent(btnView,
                                                                                                                                                                javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                                                72,
                                                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                                                                .addGap(51, 51, 51))
                                                                                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
                                                                                                                                layout
                                                                                                                                                .createSequentialGroup()
                                                                                                                                                .addPreferredGap(
                                                                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                                                Short.MAX_VALUE)
                                                                                                                                                .addComponent(btnClear)
                                                                                                                                                .addGap(133, 133,
                                                                                                                                                                133)))))));
                layout.setVerticalGroup(
                                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(layout.createSequentialGroup()
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addGap(11, 11, 11)
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                                                .addComponent(jLabel6)
                                                                                                                .addComponent(txtProductId,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addContainerGap()
                                                                                                .addComponent(btnBack)))
                                                                .addGap(25, 25, 25)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jLabel1)
                                                                                .addComponent(txtProductName,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addGap(27, 27, 27)
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                                                .addComponent(jLabel2)
                                                                                                                .addComponent(txtCategory,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addPreferredGap(
                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                                                .addComponent(btnInsert)
                                                                                                                .addComponent(btnUpdate))))
                                                                .addGap(27, 27, 27)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jLabel3)
                                                                                .addComponent(txtPrice,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addComponent(btnDelete)
                                                                                .addComponent(btnView))
                                                                .addGap(26, 26, 26)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jLabel4)
                                                                                .addComponent(txtStock,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addComponent(btnClear))
                                                                .addGap(30, 30, 30)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jLabel5)
                                                                                .addComponent(cmbSupplier,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGap(49, 49, 49)
                                                                .addComponent(jScrollPane1,
                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                254, Short.MAX_VALUE)
                                                                .addContainerGap()));

                pack();
        }// </editor-fold>//GEN-END:initComponents

        private void txtProductNameActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_txtProductNameActionPerformed
                // TODO add your handling code here:
        }// GEN-LAST:event_txtProductNameActionPerformed

        private void btnInsertActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnInsertActionPerformed
                try {

                    if (txtProductId.getText().trim().isEmpty() ||
                        txtProductName.getText().trim().isEmpty() ||
                        txtCategory.getText().trim().isEmpty() ||
                        txtPrice.getText().trim().isEmpty() ||
                        txtStock.getText().trim().isEmpty()) {

                        JOptionPane.showMessageDialog(this,
                                "All fields are required!",
                                "Input Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    int id = Integer.parseInt(txtProductId.getText().trim());
                    double price = Double.parseDouble(txtPrice.getText().trim());
                    int stock = Integer.parseInt(txtStock.getText().trim());

                    if (stock < 0) {
                        JOptionPane.showMessageDialog(this,
                                "Stock cannot be negative!",
                                "Stock Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    String supplier = cmbSupplier.getSelectedItem().toString();
                    int supplierId = Integer.parseInt(supplier.split(" - ")[0]);

                    Connection con = DBConnection.getConnection();

                    // 🔎 Duplicate check
                    String checkSql = "SELECT product_id FROM products1 WHERE product_id=?";
                    PreparedStatement checkPst = con.prepareStatement(checkSql);
                    checkPst.setInt(1, id);
                    ResultSet rs = checkPst.executeQuery();

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(this,
                                "Product ID already exists!\nUse Update instead.",
                                "Duplicate Entry",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    String sql = "INSERT INTO products1 VALUES (?, ?, ?, ?, ?, ?)";
                    PreparedStatement pst = con.prepareStatement(sql);

                    pst.setInt(1, id);
                    pst.setString(2, txtProductName.getText().trim());
                    pst.setString(3, txtCategory.getText().trim());
                    pst.setDouble(4, price);
                    pst.setInt(5, stock);
                    pst.setInt(6, supplierId);

                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(this,
                            "Product Inserted Successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                    clearFields();
                    loadProducts();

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

                        String sql = "SELECT p.product_id, p.product_name, p.category, p.price, p.stock_quantity, s.supplier_name "
                                        +
                                        "FROM products1 p JOIN suppliers s ON p.supplier_id = s.supplier_id";

                        java.sql.PreparedStatement pst = con.prepareStatement(sql);
                        java.sql.ResultSet rs = pst.executeQuery();

                        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblProducts
                                        .getModel();

                        model.setRowCount(0);

                        while (rs.next()) {
                                Object[] row = {
                                                rs.getInt("product_id"),
                                                rs.getString("product_name"),
                                                rs.getString("category"),
                                                rs.getDouble("price"),
                                                rs.getInt("stock_quantity"),
                                                rs.getString("supplier_name")
                                };
                                model.addRow(row);
                        }
                } catch (Exception e) {
                        e.printStackTrace();
                }
        }// GEN-LAST:event_btnViewActionPerformed

        private void tblProductsMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_tblProductsMouseClicked
                int row = tblProducts.getSelectedRow();

                if (row >= 0) {

                        txtProductId.setText(tblProducts.getValueAt(row, 0).toString());
                        txtProductName.setText(tblProducts.getValueAt(row, 1).toString());
                        txtCategory.setText(tblProducts.getValueAt(row, 2).toString());
                        txtPrice.setText(tblProducts.getValueAt(row, 3).toString());
                        txtStock.setText(tblProducts.getValueAt(row, 4).toString());

                        // Supplier selection
                        String supplierName = tblProducts.getValueAt(row, 5).toString();

                        for (int i = 0; i < cmbSupplier.getItemCount(); i++) {
                                if (cmbSupplier.getItemAt(i).contains(supplierName)) {
                                        cmbSupplier.setSelectedIndex(i);
                                        break;
                                }
                        }
                }
        }// GEN-LAST:event_tblProductsMouseClicked

        private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnUpdateActionPerformed
                try {

                        if (txtProductId.getText().trim().isEmpty()) {
                                JOptionPane.showMessageDialog(this,
                                                "Please select a product first!",
                                                "Warning",
                                                JOptionPane.WARNING_MESSAGE);
                                return;
                        }

                        int id = Integer.parseInt(txtProductId.getText());
                        double price = Double.parseDouble(txtPrice.getText());
                        int stock = Integer.parseInt(txtStock.getText());

                        if (stock < 0) {
                                JOptionPane.showMessageDialog(this,
                                                "Stock cannot be negative!",
                                                "Error",
                                                JOptionPane.ERROR_MESSAGE);
                                return;
                        }

                        Connection con = DBConnection.getConnection();

                        String sql = "UPDATE products1 SET product_name=?, category=?, price=?, stock_quantity=?, supplier_id=? WHERE product_id=?";

                        PreparedStatement pst = con.prepareStatement(sql);

                        String supplier = cmbSupplier.getSelectedItem().toString();
                        int supplierId = Integer.parseInt(supplier.split(" - ")[0]);

                        pst.setString(1, txtProductName.getText());
                        pst.setString(2, txtCategory.getText());
                        pst.setDouble(3, price);
                        pst.setInt(4, stock);
                        pst.setInt(5, supplierId);
                        pst.setInt(6, id);

                        pst.executeUpdate();

                        JOptionPane.showMessageDialog(this,
                                        "Product Updated Successfully!");

                        clearFields();
                        loadProducts();

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this,
                                        "Error: " + e.getMessage(),
                                        "Database Error",
                                        JOptionPane.ERROR_MESSAGE);
                }
        }// GEN-LAST:event_btnUpdateActionPerformed

        private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnDeleteActionPerformed
                try {

                        if (txtProductId.getText().trim().isEmpty()) {
                                JOptionPane.showMessageDialog(this,
                                                "Please select a product first!",
                                                "Warning",
                                                JOptionPane.WARNING_MESSAGE);
                                return;
                        }

                        int confirm = JOptionPane.showConfirmDialog(this,
                                        "Are you sure you want to delete this product?",
                                        "Confirm Delete",
                                        JOptionPane.YES_NO_OPTION);

                        if (confirm != JOptionPane.YES_OPTION) {
                                return;
                        }

                        int id = Integer.parseInt(txtProductId.getText());

                        Connection con = DBConnection.getConnection();

                        String sql = "DELETE FROM products1 WHERE product_id=?";
                        PreparedStatement pst = con.prepareStatement(sql);
                        pst.setInt(1, id);

                        int rows = pst.executeUpdate();

                        if (rows > 0) {
                                JOptionPane.showMessageDialog(this,
                                                "Product Deleted Successfully!");
                        } else {
                                JOptionPane.showMessageDialog(this,
                                                "Product not found!");
                        }

                        clearFields();
                        loadProducts(); // ✅ Auto refresh

                } catch (Exception e) {
                        JOptionPane.showMessageDialog(this,
                                        "Error: " + e.getMessage(),
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE);
                }
        }// GEN-LAST:event_btnDeleteActionPerformed

        private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnClearActionPerformed
                txtProductId.setText(""); // ✅ This clears ID
                txtProductName.setText("");
                txtCategory.setText("");
                txtPrice.setText("");
                txtStock.setText("");

                cmbSupplier.setSelectedIndex(0);

                tblProducts.clearSelection(); // ✅ Remove table highlight

        }// GEN-LAST:event_btnClearActionPerformed

        private void cmbSupplierActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cmbSupplierActionPerformed
                // TODO add your handling code here:
        }// GEN-LAST:event_cmbSupplierActionPerformed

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
                java.awt.EventQueue.invokeLater(() -> new ProductForm().setVisible(true));
        }

        // Variables declaration - do not modify//GEN-BEGIN:variables
        private javax.swing.JButton btnBack;
        private javax.swing.JButton btnClear;
        private javax.swing.JButton btnDelete;
        private javax.swing.JButton btnInsert;
        private javax.swing.JButton btnUpdate;
        private javax.swing.JButton btnView;
        private javax.swing.JComboBox<String> cmbSupplier;
        private javax.swing.JLabel jLabel1;
        private javax.swing.JLabel jLabel2;
        private javax.swing.JLabel jLabel3;
        private javax.swing.JLabel jLabel4;
        private javax.swing.JLabel jLabel5;
        private javax.swing.JLabel jLabel6;
        private javax.swing.JScrollPane jScrollPane1;
        private javax.swing.JTable tblProducts;
        private javax.swing.JTextField txtCategory;
        private javax.swing.JTextField txtPrice;
        private javax.swing.JTextField txtProductId;
        private javax.swing.JTextField txtProductName;
        private javax.swing.JTextField txtStock;
        // End of variables declaration//GEN-END:variables
}
