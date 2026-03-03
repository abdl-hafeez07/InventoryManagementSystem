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
public class OrderForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger
            .getLogger(OrderForm.class.getName());

    /**
     * Creates new form OrderForm
     */
    public OrderForm() {
        initComponents();
        generateOrderId();
        loadCustomers();
        loadProducts();
        txtOrderId.setEditable(false);
        txtPrice.setEditable(false);
        txtTotal.setEditable(false);
        setLocationRelativeTo(null);
        applyTheme();
    }

    private void applyTheme() {
        setTitle("Inventory — Create Order");
        setMinimumSize(new Dimension(960, 640));

        // ── Root ─────────────────────────────────────────────────────────
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_PRIMARY);
        setContentPane(root);

        // ── Header ─────────────────────────────────────────────────────
        root.add(UITheme.buildHeader("Create Order", btnBack), BorderLayout.NORTH);

        // ── Centre: left form | right cart table ────────────────────────
        JPanel centre = new JPanel(new BorderLayout(0, 0));
        centre.setBackground(UITheme.BG_PRIMARY);
        root.add(centre, BorderLayout.CENTER);

        // -- Left: order form (fixed 320px wide)
        JPanel leftPane = new JPanel(new BorderLayout());
        leftPane.setBackground(UITheme.BG_PANEL);
        leftPane.setPreferredSize(new Dimension(320, 0));
        leftPane.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, UITheme.BORDER_COLOR));

        jLabel1.setText("Order ID");
        UITheme.styleLabel(jLabel1);
        jLabel2.setText("Customer");
        UITheme.styleLabel(jLabel2);
        jLabel3.setText("Product");
        UITheme.styleLabel(jLabel3);
        jLabel4.setText("Unit Price");
        UITheme.styleLabel(jLabel4);
        jLabel5.setText("Quantity");
        UITheme.styleLabel(jLabel5);
        jLabel6.setText("Order Total");
        UITheme.styleLabel(jLabel6);

        UITheme.styleTextField(txtOrderId);
        UITheme.styleTextField(txtPrice);
        UITheme.styleTextField(txtQuantity);
        UITheme.styleTextField(txtTotal);
        UITheme.styleComboBox(cmbCustomer);
        UITheme.styleComboBox(cmbProduct);

        JPanel formGrid = UITheme.buildFormGrid(
                jLabel1, txtOrderId,
                jLabel2, cmbCustomer,
                jLabel3, cmbProduct,
                jLabel4, txtPrice,
                jLabel5, txtQuantity,
                jLabel6, txtTotal);
        leftPane.add(formGrid, BorderLayout.NORTH);
        centre.add(leftPane, BorderLayout.WEST);

        // -- Right: cart table
        JPanel rightPane = new JPanel(new BorderLayout());
        rightPane.setBackground(UITheme.BG_PRIMARY);

        UITheme.styleTable(tblCart);
        UITheme.styleScrollPane(jScrollPane1);
        rightPane.add(UITheme.buildTableSection("Shopping Cart", jScrollPane1), BorderLayout.CENTER);
        centre.add(rightPane, BorderLayout.CENTER);

        // ── Action bar ─────────────────────────────────────────────────
        UITheme.styleButton(btnAddToCart, UITheme.SUCCESS);
        UITheme.styleButton(btnSaveOrder, UITheme.ACCENT_PRIMARY);
        UITheme.styleButton(btnUpdateCart, UITheme.ACCENT_SECONDARY);
        UITheme.styleButton(btnRemoveFromCart, UITheme.DANGER);
        UITheme.styleButton(btnClear, UITheme.BG_INPUT);
        btnAddToCart.setText("Add to Cart");
        btnSaveOrder.setText("Save Order");
        btnUpdateCart.setText("Update Cart");
        btnRemoveFromCart.setText("Remove");
        btnClear.setText("Clear");
        root.add(UITheme.buildActionBar(btnAddToCart, btnUpdateCart, btnRemoveFromCart, btnSaveOrder, btnClear),
                BorderLayout.SOUTH);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void generateOrderId() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT order_seq.NEXTVAL FROM dual";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                txtOrderId.setText(rs.getString(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadCustomers() {
        try {
            cmbCustomer.removeAllItems();

            Connection con = DBConnection.getConnection();
            String sql = "SELECT CUSTOMER_ID, CUSTOMER_NAME FROM CUSTOMERS ORDER BY CUSTOMER_ID";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                cmbCustomer.addItem(
                        rs.getInt("CUSTOMER_ID") + " - " +
                                rs.getString("CUSTOMER_NAME"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadProducts() {
        try {
            cmbProduct.removeAllItems(); // important

            Connection con = DBConnection.getConnection();
            String sql = "SELECT product_id, product_name FROM products1 ORDER BY product_id";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                cmbProduct.addItem(
                        rs.getInt("product_id") + " - " + rs.getString("product_name"));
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
        txtOrderId = new javax.swing.JTextField();
        cmbCustomer = new javax.swing.JComboBox<>();
        cmbProduct = new javax.swing.JComboBox<>();
        txtPrice = new javax.swing.JTextField();
        txtQuantity = new javax.swing.JTextField();
        btnAddToCart = new javax.swing.JButton();
        btnRemoveFromCart = new javax.swing.JButton();
        btnSaveOrder = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCart = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        btnUpdateCart = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Order ID");

        jLabel2.setText("Customer Name");

        jLabel3.setText("Product Name");

        jLabel4.setText("Price");

        jLabel5.setText("Quantity");

        txtOrderId.addActionListener(this::txtOrderIdActionPerformed);

        cmbCustomer.setModel(
                new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbCustomer.addActionListener(this::cmbCustomerActionPerformed);

        cmbProduct.setModel(
                new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbProduct.addActionListener(this::cmbProductActionPerformed);

        txtPrice.addActionListener(this::txtPriceActionPerformed);

        txtQuantity.addActionListener(this::txtQuantityActionPerformed);
        txtQuantity.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtQuantityKeyReleased(evt);
            }
        });

        btnAddToCart.setText("ADD TO CART");
        btnAddToCart.addActionListener(this::btnAddToCartActionPerformed);

        btnRemoveFromCart.setText("REMOVE FROM CART");
        btnRemoveFromCart.addActionListener(this::btnRemoveFromCartActionPerformed);

        btnSaveOrder.setText("SAVE ORDER");
        btnSaveOrder.addActionListener(this::btnSaveOrderActionPerformed);

        btnClear.setText("CLEAR");
        btnClear.addActionListener(this::btnClearActionPerformed);

        tblCart.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {

                },
                new String[] {
                        "Product ID", "Product Name", "Quantity", "Price", "Subtotal"
                }) {
            boolean[] canEdit = new boolean[] {
                    false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        tblCart.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCartMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblCart);

        jLabel6.setText("Total");

        txtTotal.addActionListener(this::txtTotalActionPerformed);

        btnUpdateCart.setText("UPDATE");
        btnUpdateCart.addActionListener(this::btnUpdateCartActionPerformed);

        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(87, 87, 87)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 64,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(txtOrderId, javax.swing.GroupLayout.PREFERRED_SIZE, 129,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(layout
                                                                .createParallelGroup(
                                                                        javax.swing.GroupLayout.Alignment.TRAILING,
                                                                        false)
                                                                .addComponent(jLabel5,
                                                                        javax.swing.GroupLayout.Alignment.LEADING,
                                                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                        Short.MAX_VALUE)
                                                                .addComponent(jLabel4,
                                                                        javax.swing.GroupLayout.Alignment.LEADING,
                                                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                        javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                        Short.MAX_VALUE))
                                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel2)
                                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(114, 114, 114)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING,
                                                                false)
                                                        .addComponent(cmbCustomer, 0, 129, Short.MAX_VALUE)
                                                        .addComponent(cmbProduct, 0,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(txtPrice)
                                                        .addComponent(txtQuantity)
                                                        .addComponent(txtTotal))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40,
                                        Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(btnSaveOrder)
                                        .addComponent(btnAddToCart))
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnRemoveFromCart)
                                                .addGap(64, 64, 64))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnUpdateCart)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED,
                                                        javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(btnClear)
                                                .addGap(31, 31, 31))))
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(152, 152, 152)
                                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 523,
                                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addContainerGap()
                                                .addComponent(btnBack)))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(btnBack)
                                .addGap(26, 26, 26)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1)
                                        .addComponent(txtOrderId, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnAddToCart)
                                        .addComponent(btnRemoveFromCart))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(21, 21, 21)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(jLabel2)
                                                        .addComponent(cmbCustomer,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE,
                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(41, 41, 41)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(btnSaveOrder)
                                                        .addComponent(btnClear)
                                                        .addComponent(btnUpdateCart))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(cmbProduct, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(24, 24, 24)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel4)
                                        .addComponent(txtPrice, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel5)
                                        .addComponent(txtQuantity, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(28, 28, 28)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel6)
                                        .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(102, 102, 102)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 152,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(19, Short.MAX_VALUE)));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtPriceActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_txtPriceActionPerformed
        // TODO add your handling code here:
    }// GEN-LAST:event_txtPriceActionPerformed

    private void txtQuantityActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_txtQuantityActionPerformed
        // TODO add your handling code here:
    }// GEN-LAST:event_txtQuantityActionPerformed

    private void cmbCustomerActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cmbCustomerActionPerformed
        if (cmbCustomer.getSelectedItem() == null)
            return;

        String selected = cmbCustomer.getSelectedItem().toString();

        if (!selected.contains(" - "))
            return; // prevents Item 1 error

        int customerId = Integer.parseInt(selected.split(" - ")[0]);

        // do nothing else here for now
    }// GEN-LAST:event_cmbCustomerActionPerformed

    private void btnAddToCartActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnAddToCartActionPerformed
        try {

            // 1️⃣ Validate Product Selection
            if (cmbProduct.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this,
                        "Please select a product",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 2️⃣ Validate Quantity
            if (txtQuantity.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter quantity",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int qty = Integer.parseInt(txtQuantity.getText().trim());

            if (qty <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Quantity must be greater than 0",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 3️⃣ Get Selected Product Info
            String selected = cmbProduct.getSelectedItem().toString();
            int productId = Integer.parseInt(selected.split(" - ")[0]);
            String productName = selected.split(" - ")[1];

            double price = Double.parseDouble(txtPrice.getText().trim());

            // 4️⃣ Check Stock From Database
            Connection con = DBConnection.getConnection();
            String stockSql = "SELECT stock_quantity FROM products1 WHERE product_id=?";
            PreparedStatement pstStock = con.prepareStatement(stockSql);
            pstStock.setInt(1, productId);
            ResultSet rs = pstStock.executeQuery();

            if (rs.next()) {

                int availableStock = rs.getInt("stock_quantity");

                if (availableStock == 0) {
                    JOptionPane.showMessageDialog(this,
                            "Product is Out of Stock!",
                            "Stock Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (availableStock < qty) {
                    JOptionPane.showMessageDialog(this,
                            "Only " + availableStock + " items available in stock",
                            "Stock Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

            } else {
                JOptionPane.showMessageDialog(this,
                        "Product not found!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            DefaultTableModel model = (DefaultTableModel) tblCart.getModel();

            // 5️⃣ Check if product already in cart
            for (int i = 0; i < model.getRowCount(); i++) {

                int existingProductId = Integer.parseInt(model.getValueAt(i, 0).toString());

                if (existingProductId == productId) {

                    int existingQty = Integer.parseInt(model.getValueAt(i, 2).toString());

                    int newQty = existingQty + qty;

                    // Re-check stock for combined quantity
                    if (newQty > getAvailableStock(productId)) {
                        JOptionPane.showMessageDialog(this,
                                "Not enough stock for additional quantity!",
                                "Stock Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    double newSubtotal = newQty * price;

                    model.setValueAt(newQty, i, 2);
                    model.setValueAt(newSubtotal, i, 4);

                    calculateTotal();
                    txtQuantity.setText("");

                    JOptionPane.showMessageDialog(this,
                            "Quantity Updated in Cart");

                    return;
                }
            }

            // 6️⃣ Add New Row To Cart
            double subtotal = qty * price;

            model.addRow(new Object[] {
                    productId,
                    productName,
                    qty,
                    price,
                    subtotal
            });

            calculateTotal();
            txtQuantity.setText("");

            JOptionPane.showMessageDialog(this,
                    "Product Added to Cart Successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnAddToCartActionPerformed

    private void calculateTotal() {
        double total = 0;
        DefaultTableModel model = (DefaultTableModel) tblCart.getModel();

        for (int i = 0; i < model.getRowCount(); i++) {
            total += Double.parseDouble(
                    model.getValueAt(i, 4).toString());
        }

        txtTotal.setText(String.valueOf(total));
    }

    private int getAvailableStock(int productId) {

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT stock_quantity FROM products1 WHERE product_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, productId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt("stock_quantity");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    private void btnSaveOrderActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnSaveOrderActionPerformed

        try {

            if (tblCart.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Cart is empty");
                return;
            }

            Connection con = DBConnection.getConnection();
            con.setAutoCommit(false);

            int orderId = Integer.parseInt(txtOrderId.getText());
            String customerSelected = cmbCustomer.getSelectedItem().toString();
            int customerId = Integer.parseInt(customerSelected.split(" - ")[0]);

            double totalAmount = Double.parseDouble(txtTotal.getText());

            // Insert into orders1
            String orderSql = "INSERT INTO orders1 (order_id, customer_id, order_date, total_amount) " +
                    "VALUES (?, ?, SYSDATE, ?)";

            PreparedStatement pstOrder = con.prepareStatement(orderSql);
            pstOrder.setInt(1, orderId);
            pstOrder.setInt(2, customerId);
            pstOrder.setDouble(3, totalAmount);
            pstOrder.executeUpdate();

            DefaultTableModel model = (DefaultTableModel) tblCart.getModel();

            for (int i = 0; i < model.getRowCount(); i++) {

                Object pidObj = model.getValueAt(i, 0);
                Object qtyObj = model.getValueAt(i, 2);
                Object priceObj = model.getValueAt(i, 3);

                if (pidObj == null || qtyObj == null || priceObj == null) {
                    continue;
                }

                int productId = Integer.parseInt(pidObj.toString());
                int qty = Integer.parseInt(qtyObj.toString());
                double price = Double.parseDouble(priceObj.toString());

                // Insert into order_items
                String itemSql = "INSERT INTO order_items (order_item_id, order_id, product_id, quantity, price) " +
                        "VALUES (order_item_seq.NEXTVAL, ?, ?, ?, ?)";

                PreparedStatement pstItem = con.prepareStatement(itemSql);
                pstItem.setInt(1, orderId);
                pstItem.setInt(2, productId);
                pstItem.setInt(3, qty);
                pstItem.setDouble(4, price);
                pstItem.executeUpdate();

                // Update stock
                String updateStock = "UPDATE products1 SET stock_quantity = stock_quantity - ? WHERE product_id = ?";

                PreparedStatement pstStock = con.prepareStatement(updateStock);
                pstStock.setInt(1, qty);
                pstStock.setInt(2, productId);
                pstStock.executeUpdate();
            }

            con.commit();

            JOptionPane.showMessageDialog(this, "Order Saved Successfully!");

            model.setRowCount(0);
            txtTotal.setText("");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving order");
        }
    }// GEN-LAST:event_btnSaveOrderActionPerformed

    private void txtOrderIdActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_txtOrderIdActionPerformed
        // TODO add your handling code here:
    }// GEN-LAST:event_txtOrderIdActionPerformed

    private void tblCartMouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_tblCartMouseClicked

        int row = tblCart.getSelectedRow();

        if (row != -1) {

            DefaultTableModel model = (DefaultTableModel) tblCart.getModel();

            // Correct column mapping
            txtQuantity.setText(model.getValueAt(row, 2).toString());
            txtPrice.setText(model.getValueAt(row, 3).toString());
        }
    }// GEN-LAST:event_tblCartMouseClicked

    private void btnRemoveFromCartActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnRemoveFromCartActionPerformed

        int selectedRow = tblCart.getSelectedRow();

        if (selectedRow >= 0) {
            DefaultTableModel model = (DefaultTableModel) tblCart.getModel();
            model.removeRow(selectedRow);
            calculateTotal();
        } else {
            JOptionPane.showMessageDialog(this, "Select item to remove");
        }
    }// GEN-LAST:event_btnRemoveFromCartActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnClearActionPerformed
        txtQuantity.setText("");
        txtPrice.setText("");
        txtTotal.setText("");

        DefaultTableModel model = (DefaultTableModel) tblCart.getModel();
        model.setRowCount(0);

        cmbCustomer.setSelectedIndex(0);
        cmbProduct.setSelectedIndex(0);

        generateOrderId();
    }// GEN-LAST:event_btnClearActionPerformed

    private void txtTotalActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_txtTotalActionPerformed
        // TODO add your handling code here:
    }// GEN-LAST:event_txtTotalActionPerformed

    private void cmbProductActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cmbProductActionPerformed
        try {
            if (cmbProduct.getSelectedItem() == null)
                return;

            String selected = cmbProduct.getSelectedItem().toString();
            int productId = Integer.parseInt(selected.split(" - ")[0]);

            Connection con = DBConnection.getConnection();
            String sql = "SELECT price FROM products1 WHERE product_id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, productId);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                txtPrice.setText(rs.getString("price"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }// GEN-LAST:event_cmbProductActionPerformed

    private void txtQuantityKeyReleased(java.awt.event.KeyEvent evt) {// GEN-FIRST:event_txtQuantityKeyReleased
        try {
            double price = Double.parseDouble(txtPrice.getText());
            int qty = Integer.parseInt(txtQuantity.getText());

            double total = price * qty;
            txtTotal.setText(String.valueOf(total));

        } catch (Exception e) {
            txtTotal.setText("");
        }
    }// GEN-LAST:event_txtQuantityKeyReleased

    private void btnUpdateCartActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnUpdateCartActionPerformed
        int selectedRow = tblCart.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select item to update",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            int newQty = Integer.parseInt(txtQuantity.getText().trim());

            if (newQty <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Quantity must be greater than 0",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            DefaultTableModel model = (DefaultTableModel) tblCart.getModel();

            double price = Double.parseDouble(model.getValueAt(selectedRow, 3).toString());

            int productId = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());

            // 🔥 Check stock again before updating
            int availableStock = getAvailableStock(productId);

            if (newQty > availableStock) {
                JOptionPane.showMessageDialog(this,
                        "Only " + availableStock + " available in stock",
                        "Stock Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double newSubtotal = newQty * price;

            model.setValueAt(newQty, selectedRow, 2);
            model.setValueAt(newSubtotal, selectedRow, 4);

            calculateTotal(); // 🔥 IMPORTANT

            // Optional: clear input after update
            txtQuantity.setText("");

            JOptionPane.showMessageDialog(this,
                    "Cart Updated Successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter valid quantity",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnUpdateCartActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnBackActionPerformed

        Dashboard dashboard = new Dashboard();
        dashboard.setLocationRelativeTo(null); // center screen
        dashboard.setVisible(true);

        this.dispose(); // close current page
    }// GEN-LAST:event_btnBackActionPerformed

    private void clearFields() {
        txtOrderId.setText("");
        txtPrice.setText("");
    }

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
        java.awt.EventQueue.invokeLater(() -> new OrderForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddToCart;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnRemoveFromCart;
    private javax.swing.JButton btnSaveOrder;
    private javax.swing.JButton btnUpdateCart;
    private javax.swing.JComboBox<String> cmbCustomer;
    private javax.swing.JComboBox<String> cmbProduct;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblCart;
    private javax.swing.JTextField txtOrderId;
    private javax.swing.JTextField txtPrice;
    private javax.swing.JTextField txtQuantity;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables
}
