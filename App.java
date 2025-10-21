import javax.swing.*;
import java.awt.*;

public class App {
    JFrame frame;
    CardLayout cardLayout;
    JPanel mainPanel;

    // Input fields
    JTextField nameField, addressField;
    JRadioButton maleButton, femaleButton, otherButton;
    JCheckBox newsletterBox, updatesBox;

    // Store responses
    String name, address, gender;
    boolean wantsNewsletter, wantsUpdates;

    public App() {
        frame = new JFrame("User Info Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Step panels
        mainPanel.add(namePanel(), "Name");
        mainPanel.add(addressPanel(), "Address");
        mainPanel.add(genderPanel(), "Gender");
        mainPanel.add(extraPanel(), "Extras");

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    // Step 1: Name input
    private JPanel namePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Enter your name:");
        nameField = new JTextField(20);
        JButton next = new JButton("Next");

        next.addActionListener(e -> {
            name = nameField.getText().trim();
            cardLayout.show(mainPanel, "Address");
        });

        panel.add(label, BorderLayout.NORTH);
        panel.add(nameField, BorderLayout.CENTER);
        panel.add(next, BorderLayout.SOUTH);
        return panel;
    }

    // Step 2: Address input
    private JPanel addressPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Enter your address:");
        addressField = new JTextField(20);
        JButton next = new JButton("Next");

        next.addActionListener(e -> {
            address = addressField.getText().trim();
            cardLayout.show(mainPanel, "Gender");
        });

        panel.add(label, BorderLayout.NORTH);
        panel.add(addressField, BorderLayout.CENTER);
        panel.add(next, BorderLayout.SOUTH);
        return panel;
    }

    // Step 3: Gender selection
    private JPanel genderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Select your gender:");
        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        otherButton = new JRadioButton("Other");
        ButtonGroup group = new ButtonGroup();
        group.add(maleButton);
        group.add(femaleButton);
        group.add(otherButton);

        JPanel radioPanel = new JPanel();
        radioPanel.add(maleButton);
        radioPanel.add(femaleButton);
        radioPanel.add(otherButton);

        JButton next = new JButton("Next");
        next.addActionListener(e -> {
            if (maleButton.isSelected()) gender = "Male";
            else if (femaleButton.isSelected()) gender = "Female";
            else if (otherButton.isSelected()) gender = "Other";
            cardLayout.show(mainPanel, "Extras");
        });

        panel.add(label, BorderLayout.NORTH);
        panel.add(radioPanel, BorderLayout.CENTER);
        panel.add(next, BorderLayout.SOUTH);
        return panel;
    }

    // Step 4: Extra questions with checkboxes
    private JPanel extraPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Select preferences:");
        newsletterBox = new JCheckBox("Receive newsletter");
        updatesBox = new JCheckBox("Get product updates");

        JPanel checkPanel = new JPanel();
        checkPanel.add(newsletterBox);
        checkPanel.add(updatesBox);

        JButton finish = new JButton("Finish");
        finish.addActionListener(e -> {
            wantsNewsletter = newsletterBox.isSelected();
            wantsUpdates = updatesBox.isSelected();
            showSummaryWindow();
        });

        panel.add(label, BorderLayout.NORTH);
        panel.add(checkPanel, BorderLayout.CENTER);
        panel.add(finish, BorderLayout.SOUTH);
        return panel;
    }

    // Final confirmation window
    private void showSummaryWindow() {
        JFrame summaryFrame = new JFrame("Confirm Information");
        summaryFrame.setSize(350, 250);
        summaryFrame.setLayout(new BorderLayout());

        String summary = String.format(
            "<html>Name: %s<br>Address: %s<br>Gender: %s<br>Newsletter: %s<br>Updates: %s</html>",
            name, address, gender,
            wantsNewsletter ? "Yes" : "No",
            wantsUpdates ? "Yes" : "No"
        );

        JLabel infoLabel = new JLabel(summary);
        JButton confirm = new JButton("Correct");
        JButton retry = new JButton("Incorrect");

        confirm.addActionListener(e -> System.exit(0));
        retry.addActionListener(e -> {
            summaryFrame.dispose();
            cardLayout.show(mainPanel, "Name");
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(confirm);
        buttonPanel.add(retry);

        summaryFrame.add(infoLabel, BorderLayout.CENTER);
        summaryFrame.add(buttonPanel, BorderLayout.SOUTH);
        summaryFrame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::new);
    }
}