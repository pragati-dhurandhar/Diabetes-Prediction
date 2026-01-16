import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

public class UserInputApplet extends Applet implements ActionListener {
    TextField nameField, ageField, addressField;
    Button submitButton;
    Label nameLabel, ageLabel, addressLabel, displayLabel;

    public void init() {
        // Set layout to null to use absolute positioning
        setLayout(null);

        // Initialize labels
        nameLabel = new Label("Name:");
        nameLabel.setBounds(20, 20, 80, 30);
        add(nameLabel);

        ageLabel = new Label("Age:");
        ageLabel.setBounds(20, 60, 80, 30);
        add(ageLabel);

        addressLabel = new Label("Address:");
        addressLabel.setBounds(20, 100, 80, 30);
        add(addressLabel);

        // Initialize text fields
        nameField = new TextField(20);
        nameField.setBounds(100, 20, 200, 30);
        add(nameField);

        ageField = new TextField(20);
        ageField.setBounds(100, 60, 200, 30);
        add(ageField);

        addressField = new TextField(20);
        addressField.setBounds(100, 100, 200, 30);
        add(addressField);

        // Initialize submit button
        submitButton = new Button("Submit");
        submitButton.setBounds(100, 140, 100, 30);
        add(submitButton);
        submitButton.addActionListener(this);

        // Initialize display label
        displayLabel = new Label("");
        displayLabel.setBounds(20, 180, 300, 30);
        add(displayLabel);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String name = nameField.getText();
            String age = ageField.getText();
            String address = addressField.getText();

            displayLabel.setText("Name: " + name + ", Age: " + age + ", Address: " + address);
        }
    }
}
