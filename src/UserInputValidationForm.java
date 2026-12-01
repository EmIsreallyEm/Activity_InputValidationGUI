import javax.swing.*;
import java.awt.*;

public class UserInputValidationForm extends JFrame {
    private final JTextField usernameField = new JTextField(24);
    private final JTextField ageField = new JTextField(24);
    private final JLabel responseLabel = new JLabel("Enter a username and age.");

    public UserInputValidationForm() {
        super("My User Input Validation GUI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setLabelFor(usernameField);
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setLabelFor(ageField);
        JButton testButton = new JButton("Test");

        JPanel fields = new JPanel(new GridLayout(2, 2, 8, 6));
        fields.add(usernameLabel);
        fields.add(usernameField);
        fields.add(ageLabel);
        fields.add(ageField);

        JPanel results = new JPanel(new BorderLayout(0, 8));
        results.add(testButton, BorderLayout.NORTH);
        results.add(responseLabel, BorderLayout.SOUTH);

        JPanel panelMain = new JPanel(new BorderLayout(0, 10));
        panelMain.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        panelMain.add(fields, BorderLayout.NORTH);
        panelMain.add(results, BorderLayout.CENTER);
        setContentPane(panelMain);

        testButton.addActionListener(event -> validateInput());
        getRootPane().setDefaultButton(testButton);
        pack();
        setLocationRelativeTo(null);
    }

    private void validateInput() {
        String username = usernameField.getText();
        String ageText = ageField.getText().strip();

        if (username.isBlank()) {
            responseLabel.setText("Enter a username.");
        } else if (username.length() < 5) {
            responseLabel.setText("Username must have at least 5 characters.");
        } else if (username.length() > 20) {
            responseLabel.setText("Username must have no more than 20 characters.");
        } else {
            int age;
            try {
                age = Integer.parseInt(ageText);
            } catch (NumberFormatException exception) {
                responseLabel.setText("Age must be a whole number from 16 to 100.");
                return;
            }

            if (age < 16 || age > 100) {
                responseLabel.setText("Age must be between 16 and 100.");
            } else {
                responseLabel.setText("Accepted: " + username + ", age " + age + ".");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new UserInputValidationForm().setVisible(true));
    }
}
