import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UserInputSwingApp extends JFrame implements ActionListener {
    JTextField nameField, ageField, addressField;
    JButton submitButton;
    JLabel nameLabel, ageLabel, addressLabel, displayLabel;

    public UserInputSwingApp() {
        // Set layout manager
        setLayout(new FlowLayout());

        // Initialize labels
        nameLabel = new JLabel("Name:");
        add(nameLabel);

        ageLabel = new JLabel("Age:");
        add(ageLabel);

        addressLabel = new JLabel("Address:");
        add(addressLabel);

        // Initialize text fields
        nameField = new JTextField(20);
        add(nameField);

        ageField = new JTextField(20);
        add(ageField);

        addressField = new JTextField(20);
        add(addressField);

        // Initialize submit button
        submitButton = new JButton("Submit");
        add(submitButton);
        submitButton.addActionListener(this);

        // Initialize display label
        displayLabel = new JLabel("");
        add(displayLabel);

        // Set frame properties
        setTitle("User Input Form");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String name = nameField.getText();
            String age = ageField.getText();
            String address = addressField.getText();

            displayLabel.setText("Name: " + name + ", Age: " + age + ", Address: " + address);
        }
    }

    public static void main(String[] args) {
        new UserInputSwingApp();
    }
}
