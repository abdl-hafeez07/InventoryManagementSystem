package inventory;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

/**
 * UITheme — Shared visual theme for the Inventory Management System.
 * Provides color constants, fonts, borders, and layout helper methods.
 * All styling is purely visual — no business logic here.
 */
public class UITheme {

    // ─── Color Palette ─────────────────────────────────────────────────────────
    public static final Color BG_PRIMARY = new Color(0x13, 0x15, 0x2A); // Deep navy
    public static final Color BG_PANEL = new Color(0x1E, 0x21, 0x3A); // Card navy
    public static final Color BG_INPUT = new Color(0x27, 0x2B, 0x4A); // Input field bg
    public static final Color BG_HEADER = new Color(0x0F, 0x11, 0x22); // Top bar bg
    public static final Color BG_ACTION = new Color(0x1A, 0x1D, 0x35); // Bottom bar bg
    public static final Color ACCENT_PRIMARY = new Color(0x4F, 0x8E, 0xF7); // Electric blue
    public static final Color ACCENT_SECONDARY = new Color(0x6C, 0x63, 0xFF); // Indigo
    public static final Color TEXT_PRIMARY = new Color(0xE8, 0xEA, 0xF6); // Near-white
    public static final Color TEXT_SECONDARY = new Color(0x7A, 0x80, 0x9C); // Muted lavender
    public static final Color TEXT_PLACEHOLDER = new Color(0x55, 0x5A, 0x78); // Placeholder
    public static final Color SUCCESS = new Color(0x2E, 0xBD, 0x8C); // Teal-green
    public static final Color DANGER = new Color(0xE8, 0x4A, 0x62); // Coral red
    public static final Color TABLE_HEADER_BG = new Color(0x0C, 0x0E, 0x1D); // Table header
    public static final Color TABLE_ROW_ALT = new Color(0x22, 0x26, 0x40); // Alternate row
    public static final Color BORDER_COLOR = new Color(0x30, 0x34, 0x5A); // Subtle border
    public static final Color SEPARATOR_COLOR = new Color(0x25, 0x29, 0x48); // Divider

    // ─── Fonts ─────────────────────────────────────────────────────────────────
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_TABLE_HEADER = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_NAV_BUTTON = new Font("Segoe UI", Font.BOLD, 15);

    // ─── Borders ───────────────────────────────────────────────────────────────
    public static Border inputBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(7, 12, 7, 12));
    }

    public static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(0, 0, 0, 0));
    }

    // ─── Component Styling ─────────────────────────────────────────────────────
    public static void styleLabel(JLabel label) {
        label.setFont(FONT_LABEL);
        label.setForeground(TEXT_SECONDARY);
        label.setOpaque(false);
    }

    public static void styleLabelTitle(JLabel label) {
        label.setFont(FONT_HEADING);
        label.setForeground(ACCENT_PRIMARY);
        label.setOpaque(false);
    }

    public static void styleTextField(JTextField field) {
        field.setFont(FONT_INPUT);
        field.setBackground(BG_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT_PRIMARY);
        field.setBorder(inputBorder());
        field.setOpaque(true);
    }

    public static void stylePasswordField(JPasswordField field) {
        field.setFont(FONT_INPUT);
        field.setBackground(BG_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT_PRIMARY);
        field.setBorder(inputBorder());
        field.setOpaque(true);
    }

    public static void styleComboBox(JComboBox<?> combo) {
        combo.setFont(FONT_INPUT);
        combo.setBackground(BG_INPUT);
        combo.setForeground(TEXT_PRIMARY);
        combo.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        combo.setOpaque(true);
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBackground(isSelected ? ACCENT_PRIMARY : BG_INPUT);
                setForeground(TEXT_PRIMARY);
                setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
                return this;
            }
        });
    }

    public static void styleButton(JButton btn, Color bg) {
        btn.setFont(FONT_BUTTON);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));
    }

    public static void styleButtonSmall(JButton btn, Color bg) {
        btn.setFont(FONT_SMALL);
        btn.setBackground(bg);
        btn.setForeground(TEXT_SECONDARY);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 16, 6, 16));
    }

    public static void styleTable(JTable table) {
        table.setFont(FONT_INPUT);
        table.setBackground(BG_PANEL);
        table.setForeground(TEXT_PRIMARY);
        table.setGridColor(SEPARATOR_COLOR);
        table.setRowHeight(32);
        table.setShowVerticalLines(false);
        table.setSelectionBackground(ACCENT_PRIMARY);
        table.setSelectionForeground(Color.WHITE);
        table.setFocusable(false);
        table.setIntercellSpacing(new Dimension(0, 1));

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_TABLE_HEADER);
        header.setBackground(TABLE_HEADER_BG);
        header.setForeground(TEXT_SECONDARY);
        header.setPreferredSize(new Dimension(header.getWidth(), 38));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));
        header.setReorderingAllowed(false);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, col);
                setOpaque(true);
                if (isSelected) {
                    setBackground(ACCENT_PRIMARY);
                    setForeground(Color.WHITE);
                } else {
                    setBackground(row % 2 == 0 ? BG_PANEL : TABLE_ROW_ALT);
                    setForeground(TEXT_PRIMARY);
                }
                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                return this;
            }
        });
    }

    public static void styleScrollPane(JScrollPane sp) {
        sp.setBorder(BorderFactory.createLineBorder(BORDER_COLOR, 1));
        sp.getViewport().setBackground(BG_PANEL);
        sp.setBackground(BG_PANEL);
        sp.getVerticalScrollBar().setBackground(BG_PANEL);
        sp.getHorizontalScrollBar().setBackground(BG_PANEL);
    }

    // ─── Layout Builders ───────────────────────────────────────────────────────

    /**
     * Standard page header: dark bar with title on the left and a Back button on
     * the right.
     * Pass null for backBtn if no back button is needed.
     */
    public static JPanel buildHeader(String title, JButton backBtn) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_HEADER);
        header.setPreferredSize(new Dimension(0, 58));
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR),
                BorderFactory.createEmptyBorder(0, 24, 0, 16)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_TITLE);
        titleLabel.setForeground(TEXT_PRIMARY);
        header.add(titleLabel, BorderLayout.WEST);

        if (backBtn != null) {
            backBtn.setText("Back");
            styleButtonSmall(backBtn, BG_INPUT);
            JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 12));
            right.setOpaque(false);
            right.add(backBtn);
            header.add(right, BorderLayout.EAST);
        }
        return header;
    }

    /**
     * Action bar at the bottom of a CRUD form.
     * Buttons are passed in display order; styling colours must be set beforehand.
     */
    public static JPanel buildActionBar(JButton... buttons) {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        bar.setBackground(BG_ACTION);
        bar.setPreferredSize(new Dimension(0, 58));
        bar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR));
        for (JButton btn : buttons) {
            bar.add(btn);
        }
        return bar;
    }

    /**
     * Builds a 2-column GridBagLayout form panel.
     * Pass pairs of (JLabel, JComponent) in order.
     */
    public static JPanel buildFormGrid(Object... labelFieldPairs) {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BG_PANEL);
        form.setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));

        GridBagConstraints lblC = new GridBagConstraints();
        lblC.anchor = GridBagConstraints.LINE_END;
        lblC.insets = new Insets(10, 8, 10, 16);
        lblC.gridx = 0;

        GridBagConstraints fldC = new GridBagConstraints();
        fldC.anchor = GridBagConstraints.LINE_START;
        fldC.fill = GridBagConstraints.HORIZONTAL;
        fldC.weightx = 1.0;
        fldC.insets = new Insets(10, 0, 10, 8);
        fldC.gridx = 1;

        int row = 0;
        for (int i = 0; i + 1 < labelFieldPairs.length; i += 2) {
            lblC.gridy = row;
            fldC.gridy = row;
            form.add((Component) labelFieldPairs[i], lblC);
            form.add((Component) labelFieldPairs[i + 1], fldC);
            row++;
        }
        return form;
    }

    /**
     * Wraps a JScrollPane in a titled section panel.
     */
    public static JPanel buildTableSection(String sectionTitle, JScrollPane scrollPane) {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(BG_PRIMARY);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        if (sectionTitle != null && !sectionTitle.isEmpty()) {
            JLabel lbl = new JLabel(sectionTitle.toUpperCase());
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
            lbl.setForeground(TEXT_PLACEHOLDER);
            lbl.setBorder(BorderFactory.createEmptyBorder(0, 2, 6, 0));
            panel.add(lbl, BorderLayout.NORTH);
        }
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    /**
     * A horizontal separator with some vertical padding.
     */
    public static JSeparator buildSeparator() {
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_COLOR);
        sep.setBackground(BG_PRIMARY);
        return sep;
    }
}
