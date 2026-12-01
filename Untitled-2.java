import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TransportPanel {

    public static void main(String[] args) {

        JFrame frame = new JFrame("AI Public Transport Tracking System");
        frame.setSize(1100, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 248, 252));

        // ================= SIDEBAR =================
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 700));
        sidebar.setBackground(new Color(15, 150, 190));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("🚌  AI TRANSPORT");
        logo.setFont(new Font("Arial", Font.BOLD, 20));
        logo.setForeground(Color.WHITE);
        logo.setBorder(BorderFactory.createEmptyBorder(25, 20, 30, 10));

        sidebar.add(logo);

        JButton dashboardBtn = createMenuButton("▣  Dashboard");
        JButton routeBtn = createMenuButton("➜  Routes");
        JButton busBtn = createMenuButton("▣  Buses");
        JButton ticketBtn = createMenuButton("▤  Tickets");
        JButton customerBtn = createMenuButton("●  Customers");

        sidebar.add(dashboardBtn);
        sidebar.add(routeBtn);
        sidebar.add(busBtn);
        sidebar.add(ticketBtn);
        sidebar.add(customerBtn);

        sidebar.add(Box.createVerticalGlue());

        JButton logoutBtn = createMenuButton("↪  Log-out");
        sidebar.add(logoutBtn);

        // ================= CONTENT =================
        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        content.setBackground(new Color(245, 248, 252));

        // ================= HEADER =================
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel title = new JLabel("AI Assisted Public Transport");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(20, 60, 100));

        JLabel subtitle = new JLabel(
                "Manage buses, routes and intelligent transport tracking"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.GRAY);

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setBackground(Color.WHITE);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        // ================= CENTER =================
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        centerPanel.setBackground(new Color(245, 248, 252));

        // ================= FORM PANEL =================
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 230)),
                "Bus Management"
        ));

        formPanel.setLayout(new GridLayout(8, 2, 10, 10));

        JLabel busNameLabel = new JLabel("Bus Name");
        JLabel licenseLabel = new JLabel("License Plate");
        JLabel capacityLabel = new JLabel("Capacity");
        JLabel vipLabel = new JLabel("VIP Seat Total");
        JLabel priceLabel = new JLabel("Price");
        JLabel routeLabel = new JLabel("Route");

        JTextField busNameField = new JTextField();
        JTextField licenseField = new JTextField();
        JTextField capacityField = new JTextField();
        JTextField vipField = new JTextField();
        JTextField priceField = new JTextField();

        JComboBox<String> routeBox = new JComboBox<>(
                new String[]{
                        "Choose Route",
                        "22A - Central to Technology Park",
                        "18B - Railway Station to Airport",
                        "10C - Bus Stand to IT Park",
                        "45A - City Center to University"
                }
        );

        JButton addButton = new JButton("+ Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton resetButton = new JButton("Reset");

        addButton.setBackground(new Color(15, 150, 190));
        addButton.setForeground(Color.WHITE);

        updateButton.setBackground(new Color(75, 170, 200));
        updateButton.setForeground(Color.WHITE);

        deleteButton.setBackground(new Color(220, 80, 80));
        deleteButton.setForeground(Color.WHITE);

        resetButton.setBackground(new Color(80, 120, 170));
        resetButton.setForeground(Color.WHITE);

        formPanel.add(busNameLabel);
        formPanel.add(busNameField);

        formPanel.add(licenseLabel);
        formPanel.add(licenseField);

        formPanel.add(capacityLabel);
        formPanel.add(capacityField);

        formPanel.add(vipLabel);
        formPanel.add(vipField);

        formPanel.add(priceLabel);
        formPanel.add(priceField);

        formPanel.add(routeLabel);
        formPanel.add(routeBox);

        formPanel.add(addButton);
        formPanel.add(updateButton);

        formPanel.add(deleteButton);
        formPanel.add(resetButton);

        // ================= TABLE PANEL =================
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 230)),
                "Available Buses"
        ));

        JPanel searchPanel = new JPanel(new BorderLayout(5, 5));
        searchPanel.setBackground(Color.WHITE);

        JTextField searchField = new JTextField();
        JButton searchButton = new JButton("Search");

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);

        String[] columns = {
                "ID",
                "Bus Name",
                "License",
                "Capacity",
                "VIP",
                "Route",
                "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        model.addRow(new Object[]{
                "1", "Thailha", "25B-6658", "50",
                "10", "22A", "On Time"
        });

        model.addRow(new Object[]{
                "2", "Van Minh", "37B-2323", "45",
                "8", "18B", "Running"
        });

        model.addRow(new Object[]{
                "3", "Binh An Bus", "ABC-2234", "55",
                "12", "10C", "Delayed"
        });

        model.addRow(new Object[]{
                "4", "VietAnh", "23S-4489", "48",
                "10", "45A", "On Time"
        });

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane tableScroll = new JScrollPane(table);

        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(tableScroll, BorderLayout.CENTER);

        centerPanel.add(formPanel);
        centerPanel.add(tablePanel);

        // ================= AI ASSISTANT =================
        JPanel aiPanel = new JPanel(new BorderLayout(10, 10));
        aiPanel.setBackground(new Color(230, 245, 250));
        aiPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(15, 150, 190), 1
                ),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JLabel aiTitle = new JLabel(
                "🤖 AI Assistant - Public Transport Intelligence"
        );
        aiTitle.setFont(new Font("Arial", Font.BOLD, 16));
        aiTitle.setForeground(new Color(15, 100, 150));

        JTextArea aiResult = new JTextArea(4, 30);
        aiResult.setEditable(false);
        aiResult.setFont(new Font("Arial", Font.PLAIN, 13));
        aiResult.setBackground(Color.WHITE);

        aiResult.setText(
                "AI Assistant Ready\n" +
                "Select a bus and click 'Track Bus' to view\n" +
                "estimated arrival time and transport status."
        );

        JButton trackButton = new JButton("Track Bus with AI");

        trackButton.setBackground(new Color(15, 150, 190));
        trackButton.setForeground(Color.WHITE);

        aiPanel.add(aiTitle, BorderLayout.NORTH);
        aiPanel.add(new JScrollPane(aiResult), BorderLayout.CENTER);
        aiPanel.add(trackButton, BorderLayout.EAST);

        // ================= BUTTON ACTIONS =================

        addButton.addActionListener(e -> {

            String name = busNameField.getText();
            String license = licenseField.getText();
            String capacity = capacityField.getText();
            String vip = vipField.getText();

            if (name.isEmpty() || license.isEmpty()) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please enter Bus Name and License Plate."
                );

                return;
            }

            String route = routeBox.getSelectedItem().toString();

            model.addRow(new Object[]{
                    model.getRowCount() + 1,
                    name,
                    license,
                    capacity,
                    vip,
                    route,
                    "Available"
            });

            JOptionPane.showMessageDialog(
                    frame,
                    "Bus added successfully!"
            );
        });

        updateButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select a bus from the table."
                );

                return;
            }

            model.setValueAt(busNameField.getText(), row, 1);
            model.setValueAt(licenseField.getText(), row, 2);
            model.setValueAt(capacityField.getText(), row, 3);
            model.setValueAt(vipField.getText(), row, 4);

            JOptionPane.showMessageDialog(
                    frame,
                    "Bus information updated."
            );
        });

        deleteButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select a bus to delete."
                );

                return;
            }

            model.removeRow(row);
        });

        resetButton.addActionListener(e -> {

            busNameField.setText("");
            licenseField.setText("");
            capacityField.setText("");
            vipField.setText("");
            priceField.setText("");

            routeBox.setSelectedIndex(0);
        });

        trackButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Select a bus from the table first."
                );

                return;
            }

            String bus = model.getValueAt(row, 1).toString();
            String route = model.getValueAt(row, 5).toString();

            aiResult.setText(
                    "🤖 AI Transport Analysis\n\n" +
                    "Bus: " + bus + "\n" +
                    "Route: " + route + "\n" +
                    "Status: On Time\n" +
                    "Estimated Arrival: 8 minutes\n" +
                    "Traffic Level: Moderate\n" +
                    "AI Recommendation: Bus is suitable for your journey."
            );
        });

        searchButton.addActionListener(e -> {

            String search = searchField.getText().toLowerCase();

            for (int i = 0; i < model.getRowCount(); i++) {

                String busName =
                        model.getValueAt(i, 1).toString().toLowerCase();

                String license =
                        model.getValueAt(i, 2).toString().toLowerCase();

                if (busName.contains(search)
                        || license.contains(search)) {

                    table.setRowSelectionInterval(i, i);

                    return;
                }
            }

            JOptionPane.showMessageDialog(
                    frame,
                    "No bus found."
            );
        });

        // ================= TABLE SELECTION =================

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row != -1) {

                busNameField.setText(
                        model.getValueAt(row, 1).toString()
                );

                licenseField.setText(
                        model.getValueAt(row, 2).toString()
                );

                capacityField.setText(
                        model.getValueAt(row, 3).toString()
                );

                vipField.setText(
                        model.getValueAt(row, 4).toString()
                );
            }
        });

        // ================= ADD TO FRAME =================

        content.add(header, BorderLayout.NORTH);
        content.add(centerPanel, BorderLayout.CENTER);
        content.add(aiPanel, BorderLayout.SOUTH);

        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(content, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    // ================= MENU BUTTON =================

    private static JButton createMenuButton(String text) {

        JButton button = new JButton(text);

        button.setMaximumSize(
                new Dimension(210, 50)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(new Color(15, 150, 190));

        button.setBorderPainted(false);
        button.setFocusPainted(false);

        return button;
    }
}