import javax.swing.*;
import java.awt.*;

public class TransportPanel {
    public static void main(String[] args) {
        JFrame frame = new JFrame(
            "AI Public Transport Tracking System"
        );

        frame.setSize(750, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(
            15, 15, 15, 15
        ));
        mainPanel.setBackground(new Color(240, 245, 255));

        JLabel title = new JLabel(
            "AI Assistance - Public Transport Tracking System",
            SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(25, 75, 135));
        title.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 15));
        inputPanel.setBorder(BorderFactory.createTitledBorder(
            "Plan Your Journey"
        ));

        JTextField routeField = new JTextField("22A");
        JTextField fromField = new JTextField("Central Bus Stand");
        JTextField toField = new JTextField("Technology Park");

        JButton trackButton = new JButton("Track Bus");
        JButton clearButton = new JButton("Clear");

        inputPanel.add(new JLabel("Route Number:"));
        inputPanel.add(routeField);
        inputPanel.add(new JLabel("From:"));
        inputPanel.add(fromField);
        inputPanel.add(new JLabel("To:"));
        inputPanel.add(toField);
        inputPanel.add(trackButton);
        inputPanel.add(clearButton);

        JTextArea result = new JTextArea(8, 25);
        result.setEditable(false);
        result.setFont(new Font("Arial", Font.PLAIN, 14));
        result.setText("Bus tracking details will appear here.");

        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createTitledBorder(
            "Bus Tracking Details"
        ));
        resultPanel.add(new JScrollPane(result), BorderLayout.CENTER);

        JLabel aiLabel = new JLabel(
            "AI Assistant: Find bus details and estimated arrival time."
        );
        aiLabel.setForeground(new Color(20, 90, 160));

        trackButton.addActionListener(e -> {
            result.setText(
                "Route Number: " + routeField.getText() +
                "\nFrom: " + fromField.getText() +
                "\nTo: " + toField.getText() +
                "\n\nStatus: Sample tracking information" +
                "\nETA: Connect a live transport data source."
            );
        });

        clearButton.addActionListener(e -> {
            routeField.setText("");
            fromField.setText("");
            toField.setText("");
            result.setText("");
        });

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.add(inputPanel);
        centerPanel.add(resultPanel);
        centerPanel.setBackground(new Color(240, 245, 255));

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(aiLabel, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}