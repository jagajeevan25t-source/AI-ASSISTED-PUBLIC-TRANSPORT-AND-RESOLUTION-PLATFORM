import java.awt.*;
import java.awt.geom.*;
import java.text.*;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.*;
import javax.swing.table.*;

/**
 * Hyper Bus System - "Buses" screen (Java Swing + AWT)
 * Compile: javac TransportPanel.java
 * Run    : java TransportPanel
 */
public class TransportPanel extends JFrame {

    // ---------- colours ----------
    private static final Color SIDE_TOP    = new Color(110, 220, 240);
    private static final Color SIDE_BOTTOM = new Color(30, 150, 190);
    private static final Color TEAL        = new Color(0, 105, 120);
    private static final Color SKY         = new Color(80, 190, 235);
    private static final Color RED         = new Color(240, 100, 90);
    private static final Color SLATE       = new Color(85, 105, 130);
    private static final Color BG          = new Color(238, 240, 243);
    private static final Font  FONT        = new Font("SansSerif", Font.PLAIN, 12);

    // ---------- components ----------
    private DefaultTableModel model;
    private JTable table;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField tfName, tfPlate, tfCapacity, tfVip, tfPrice;
    private JComboBox<String> cbRoute;
    private JTextField tfSearch;
    private int nextId = 10;

    private final DecimalFormat priceFmt;

    public TransportPanel() {
        super("Hyper Bus System");
        DecimalFormatSymbols sym = new DecimalFormatSymbols(Locale.US);
        sym.setGroupingSeparator('.');
        priceFmt = new DecimalFormat("#,###", sym);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(8, 0));
        root.setBackground(BG);
        root.add(buildSidebar(), BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout(8, 0));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(6, 0, 6, 6));
        content.add(buildFormPanel(), BorderLayout.WEST);
        content.add(buildTablePanel(), BorderLayout.CENTER);
        root.add(content, BorderLayout.CENTER);

        setContentPane(root);
        loadSampleData();
    }

    // =====================================================================
    //  SIDEBAR
    // =====================================================================
    private JPanel buildSidebar() {
        JPanel side = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, SIDE_TOP, 0, getHeight(), SIDE_BOTTOM));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setPreferredSize(new Dimension(190, 0));
        side.setBorder(new EmptyBorder(30, 15, 20, 15));

        JLabel logo = new JLabel(new BusIcon(48, 48, new Color(20, 30, 40)));
        logo.setAlignmentX(CENTER_ALIGNMENT);
        side.add(logo);
        side.add(Box.createVerticalStrut(15));

        JLabel title = new JLabel("Hyper Bus System");
        title.setFont(new Font("SansSerif", Font.PLAIN, 15));
        title.setForeground(new Color(20, 30, 50));
        title.setAlignmentX(CENTER_ALIGNMENT);
        side.add(title);
        side.add(Box.createVerticalStrut(15));

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(30, 90, 140));
        sep.setMaximumSize(new Dimension(160, 2));
        side.add(sep);
        side.add(Box.createVerticalStrut(20));

        String[] items = {"Dashboard", "Route", "Buses", "Ticket", "Customer"};
        for (String s : items) {
            side.add(navButton(s, s.equals("Buses")));
            side.add(Box.createVerticalStrut(14));
        }
        side.add(Box.createVerticalGlue());
        JButton logout = navButton("Log-out", false);
        logout.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this, "Do you want to log out?", "Log-out",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) System.exit(0);
        });
        side.add(logout);
        return side;
    }

    private JButton navButton(String text, boolean active) {
        JButton b = new JButton("  " + text);
        b.setFont(FONT);
        b.setForeground(Color.WHITE);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setContentAreaFilled(active);
        b.setBackground(new Color(255, 255, 255, 50));
        b.setBorder(new EmptyBorder(6, 8, 6, 8));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setAlignmentX(LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(170, 30));
        b.setIcon(new DotIcon());
        return b;
    }

    // =====================================================================
    //  FORM PANEL
    // =====================================================================
    private JPanel buildFormPanel() {
        JPanel p = roundedPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setPreferredSize(new Dimension(160, 0));
        p.setBorder(new EmptyBorder(8, 8, 8, 8));

        tfName     = new JTextField();
        tfPlate    = new JTextField();
        tfCapacity = new JTextField();
        tfVip      = new JTextField();
        tfPrice    = new JTextField();

        addField(p, "Bus name", tfName);
        addField(p, "License plate", tfPlate);
        addField(p, "Capacity", tfCapacity);
        addField(p, "VIP_seat_total", tfVip);
        addField(p, "Price", tfPrice);

        p.add(label("Route"));
        p.add(Box.createVerticalStrut(4));
        cbRoute = new JComboBox<>(new String[]{"Choose", "Hanoi-LaiChau", "Hanoi-Vinh", "Hanoi-NhaTrang",
                "Hanoi-ThaiBinh", "Hanoi-Haiphong", "Hanoi-Sapa", "Hanoi-Danang"});
        cbRoute.setFont(new Font("SansSerif", Font.ITALIC, 11));
        cbRoute.setBackground(Color.WHITE);
        cbRoute.setMaximumSize(new Dimension(105, 26));
        cbRoute.setAlignmentX(LEFT_ALIGNMENT);
        p.add(cbRoute);
        p.add(Box.createVerticalStrut(14));

        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(130, 2));
        sep.setAlignmentX(LEFT_ALIGNMENT);
        p.add(sep);
        p.add(Box.createVerticalStrut(14));

        JButton add    = actionButton("+ Add", TEAL);
        JButton update = actionButton("Update", SKY);
        JButton delete = actionButton("- Delete", RED);
        JButton reset  = actionButton("Reset", SLATE);

        JPanel row1 = new JPanel(new GridLayout(1, 2, 8, 0));
        row1.setOpaque(false);
        row1.add(add); row1.add(update);
        row1.setMaximumSize(new Dimension(135, 30));
        row1.setAlignmentX(LEFT_ALIGNMENT);

        JPanel row2 = new JPanel(new GridLayout(1, 2, 8, 0));
        row2.setOpaque(false);
        row2.add(delete); row2.add(reset);
        row2.setMaximumSize(new Dimension(135, 30));
        row2.setAlignmentX(LEFT_ALIGNMENT);

        p.add(row1);
        p.add(Box.createVerticalStrut(10));
        p.add(row2);
        p.add(Box.createVerticalGlue());

        add.addActionListener(e -> addBus());
        update.addActionListener(e -> updateBus());
        delete.addActionListener(e -> deleteBus());
        reset.addActionListener(e -> resetForm());
        return p;
    }

    private void addField(JPanel p, String name, JTextField tf) {
        p.add(label(name));
        p.add(Box.createVerticalStrut(4));
        tf.setFont(FONT);
        tf.setMaximumSize(new Dimension(105, 26));
        tf.setAlignmentX(LEFT_ALIGNMENT);
        tf.setBorder(new CompoundBorder(new LineBorder(new Color(215, 215, 215), 1, true),
                new EmptyBorder(2, 5, 2, 5)));
        p.add(tf);
        p.add(Box.createVerticalStrut(10));
    }

    private JLabel label(String t) {
        JLabel l = new JLabel(t);
        l.setFont(FONT);
        l.setAlignmentX(LEFT_ALIGNMENT);
        return l;
    }

    private JButton actionButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.PLAIN, 11));
        b.setForeground(Color.WHITE);
        b.setBackground(bg);
        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setMargin(new Insets(4, 4, 4, 4));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    // =====================================================================
    //  TABLE PANEL
    // =====================================================================
    private JPanel buildTablePanel() {
        JPanel p = roundedPanel();
        p.setLayout(new BorderLayout(0, 8));
        p.setBorder(new EmptyBorder(8, 8, 8, 8));

        // top bar: search + bus picture
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        tfSearch = new JTextField() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                            RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(Color.GRAY);
                    g2.setFont(FONT);
                    g2.drawString("Search", 24, getHeight() / 2 + 4);
                    g2.dispose();
                }
            }
        };
        tfSearch.setPreferredSize(new Dimension(220, 26));
        tfSearch.setBorder(new CompoundBorder(new LineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(2, 22, 2, 5)));
        tfSearch.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { filter(); }
            public void removeUpdate(DocumentEvent e)  { filter(); }
            public void changedUpdate(DocumentEvent e) { filter(); }
        });
        JPanel searchWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 12));
        searchWrap.setOpaque(false);
        searchWrap.add(tfSearch);

        JLabel pic = new JLabel(new BusIcon(95, 50, new Color(90, 100, 115)));
        top.add(searchWrap, BorderLayout.WEST);
        top.add(pic, BorderLayout.EAST);
        p.add(top, BorderLayout.NORTH);

        // table
        String[] cols = {"ID", "Name", "License_plate", "Capacity", "VIP_seat", "Price", "Route", "Status"};
        model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model) {
            @Override public Component prepareRenderer(TableCellRenderer r, int row, int col) {
                Component c = super.prepareRenderer(r, row, col);
                if (!isRowSelected(row))
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                return c;
            }
        };
        table.setFont(new Font("SansSerif", Font.PLAIN, 10));
        table.setRowHeight(17);
        table.setGridColor(new Color(225, 225, 225));
        table.setSelectionBackground(new Color(180, 225, 245));
        table.setSelectionForeground(Color.BLACK);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 10));
        table.getTableHeader().setBackground(new Color(235, 235, 235));
        table.getTableHeader().setReorderingAllowed(false);
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        int[] widths = {25, 65, 75, 55, 55, 70, 80, 70};
        for (int i = 0; i < widths.length; i++)
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i : new int[]{3, 4}) table.getColumnModel().getColumn(i).setCellRenderer(center);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillFormFromSelection();
        });

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(new LineBorder(new Color(200, 200, 200)));
        sp.getViewport().setBackground(Color.WHITE);
        p.add(sp, BorderLayout.CENTER);

        // bottom bar: refresh + pager
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        JButton refresh = new JButton("\u21BB");
        refresh.setBorderPainted(false);
        refresh.setContentAreaFilled(false);
        refresh.setFocusPainted(false);
        refresh.addActionListener(e -> { tfSearch.setText(""); resetForm(); });
        JPanel pager = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        pager.setOpaque(false);
        JButton prev = pagerBtn("<");
        JButton next = pagerBtn(">");
        JPanel mid = new JPanel();
        mid.setBackground(new Color(225, 228, 232));
        mid.setPreferredSize(new Dimension(10, 22));
        pager.add(prev); pager.add(mid); pager.add(next);
        bottom.add(refresh, BorderLayout.WEST);
        bottom.add(pager, BorderLayout.CENTER);
        p.add(bottom, BorderLayout.SOUTH);
        return p;
    }

    private JButton pagerBtn(String t) {
        JButton b = new JButton(t);
        b.setPreferredSize(new Dimension(24, 22));
        b.setMargin(new Insets(0, 0, 0, 0));
        b.setFocusPainted(false);
        b.setBackground(new Color(225, 228, 232));
        b.setBorder(new LineBorder(new Color(200, 200, 200), 1, true));
        return b;
    }

    // =====================================================================
    //  LOGIC
    // =====================================================================
    private void loadSampleData() {
        addRow(1, "Thaiha",     "25B-6658", 30, 10, 350000, "Hanoi-LaiChau");
        addRow(3, "Van Minh",   "37B-2323", 30, 10, 310000, "Hanoi-Vinh");
        addRow(4, "Binh An Bus","ABC-2234", 30, 8,  300000, "Hanoi-NhaTrang");
        addRow(5, "VietAnh",    "23S-4489", 30, 10, 150000, "Hanoi-ThaiBinh");
        addRow(6, "QuangMinh",  "36A-2954", 30, 5,  200000, "Hanoi-Haiphong");
        addRow(7, "SapaBus",    "30H-2154", 24, 4,  350000, "Hanoi-Sapa");
        addRow(9, "DanangBus",  "50C-2345", 30, 5,  200000, "Hanoi-Danang");
    }

    private void addRow(int id, String name, String plate, int cap, int vip, long price, String route) {
        model.addRow(new Object[]{id, name, plate, cap, vip, priceFmt.format(price) + " \u0111", route, "AVAILABLE"});
    }

    private void filter() {
        String t = tfSearch.getText().trim();
        sorter.setRowFilter(t.isEmpty() ? null : RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(t)));
    }

    /** Validates the form; returns parsed numbers {capacity, vip, price} or null. */
    private long[] validateForm() {
        if (tfName.getText().trim().isEmpty() || tfPlate.getText().trim().isEmpty()
                || cbRoute.getSelectedIndex() == 0) {
            error("Please fill in bus name, license plate and choose a route.");
            return null;
        }
        try {
            long cap   = Long.parseLong(tfCapacity.getText().trim());
            long vip   = Long.parseLong(tfVip.getText().trim());
            long price = Long.parseLong(tfPrice.getText().trim());
            if (vip > cap) { error("VIP seats cannot exceed capacity."); return null; }
            return new long[]{cap, vip, price};
        } catch (NumberFormatException ex) {
            error("Capacity, VIP seats and price must be numbers.");
            return null;
        }
    }

    private void addBus() {
        long[] n = validateForm();
        if (n == null) return;
        addRow(nextId++, tfName.getText().trim(), tfPlate.getText().trim(),
                (int) n[0], (int) n[1], n[2], (String) cbRoute.getSelectedItem());
        resetForm();
    }

    private void updateBus() {
        int v = table.getSelectedRow();
        if (v < 0) { error("Select a bus in the table first."); return; }
        long[] n = validateForm();
        if (n == null) return;
        int r = table.convertRowIndexToModel(v);
        model.setValueAt(tfName.getText().trim(), r, 1);
        model.setValueAt(tfPlate.getText().trim(), r, 2);
        model.setValueAt((int) n[0], r, 3);
        model.setValueAt((int) n[1], r, 4);
        model.setValueAt(priceFmt.format(n[2]) + " \u0111", r, 5);
        model.setValueAt(cbRoute.getSelectedItem(), r, 6);
        resetForm();
    }

    private void deleteBus() {
        int v = table.getSelectedRow();
        if (v < 0) { error("Select a bus in the table first."); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete the selected bus?", "Confirm",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            model.removeRow(table.convertRowIndexToModel(v));
            resetForm();
        }
    }

    private void resetForm() {
        tfName.setText(""); tfPlate.setText(""); tfCapacity.setText("");
        tfVip.setText("");  tfPrice.setText("");
        cbRoute.setSelectedIndex(0);
        table.clearSelection();
    }

    private void fillFormFromSelection() {
        int v = table.getSelectedRow();
        if (v < 0) return;
        int r = table.convertRowIndexToModel(v);
        tfName.setText(model.getValueAt(r, 1).toString());
        tfPlate.setText(model.getValueAt(r, 2).toString());
        tfCapacity.setText(model.getValueAt(r, 3).toString());
        tfVip.setText(model.getValueAt(r, 4).toString());
        tfPrice.setText(model.getValueAt(r, 5).toString().replaceAll("[^0-9]", ""));
        cbRoute.setSelectedItem(model.getValueAt(r, 6));
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Warning", JOptionPane.WARNING_MESSAGE);
    }

    // =====================================================================
    //  HELPERS
    // =====================================================================
    private JPanel roundedPanel() {
        JPanel p = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 12, 12));
                g2.setColor(new Color(220, 222, 226));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 12, 12));
                g2.dispose();
            }
        };
        p.setOpaque(false);
        return p;
    }

    /** Small bus drawn with Java2D (used as logo and header picture). */
    static class BusIcon implements Icon {
        private final int w, h; private final Color c;
        BusIcon(int w, int h, Color c) { this.w = w; this.h = h; this.c = c; }
        public int getIconWidth()  { return w; }
        public int getIconHeight() { return h; }
        public void paintIcon(Component comp, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.translate(x, y);
            g2.setColor(c);
            g2.fillRoundRect(0, 0, w, (int) (h * 0.82), h / 5, h / 5);
            g2.setColor(Color.WHITE);
            int wy = (int) (h * 0.12), wh = (int) (h * 0.32);
            g2.fillRoundRect((int) (w * 0.1), wy, (int) (w * 0.8), wh, 6, 6);
            g2.fillRect((int) (w * 0.1), (int) (h * 0.55), (int) (w * 0.18), (int) (h * 0.1));
            g2.fillRect((int) (w * 0.72), (int) (h * 0.55), (int) (w * 0.18), (int) (h * 0.1));
            g2.setColor(c);
            int d = (int) (h * 0.22);
            g2.fillOval((int) (w * 0.15), (int) (h * 0.72), d, d);
            g2.fillOval((int) (w * 0.85) - d, (int) (h * 0.72), d, d);
            g2.dispose();
        }
    }

    /** Tiny white square used as nav icon placeholder. */
    static class DotIcon implements Icon {
        public int getIconWidth()  { return 14; }
        public int getIconHeight() { return 14; }
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(x, y, 13, 13, 4, 4);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new TransportPanel().setVisible(true));
    }
}