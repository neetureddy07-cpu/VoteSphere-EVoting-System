package ui;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.time.LocalDate;
import java.time.Period;
import service.VoterService;

public class VoterRegistration {

    public static void showRegistration() {

        JFrame frame = new JFrame("VoteSphere - Voter Registration");
        frame.setSize(600, 780);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(0, 2, 12, 12));
        panel.setBackground(new Color(15, 23, 42));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("VOTER REGISTRATION");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 21));

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField mobileField = new JTextField();
        JTextField usernameField = new JTextField();
        JTextField proofNumberField = new JTextField();

        JPasswordField passwordField = new JPasswordField();
        JPasswordField confirmField = new JPasswordField();

        JComboBox<Integer> dayBox = new JComboBox<>();
        JComboBox<Integer> monthBox = new JComboBox<>();
        JComboBox<Integer> yearBox = new JComboBox<>();

        for (int i = 1; i <= 31; i++) {
            dayBox.addItem(i);
        }

        for (int i = 1; i <= 12; i++) {
            monthBox.addItem(i);
        }

        int currentYear = LocalDate.now().getYear();

        for (int i = currentYear; i >= 1900; i--) {
            yearBox.addItem(i);
        }

        JPanel dobPanel = new JPanel(new GridLayout(1, 3, 5, 5));
        dobPanel.add(dayBox);
        dobPanel.add(monthBox);
        dobPanel.add(yearBox);

        JLabel ageLabel = new JLabel("Age will be calculated");
        ageLabel.setForeground(Color.WHITE);

        String[] proofTypes = {
            "Select Proof", "Demo ID", "College ID", "Other"
        };

        JComboBox<String> proofBox = new JComboBox<>(proofTypes);

        JLabel fileLabel = new JLabel("No file selected");
        fileLabel.setForeground(Color.WHITE);

        JButton uploadButton = new JButton("Choose Sample File");
        final String[] selectedFile = {null};

        uploadButton.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();

            if (chooser.showOpenDialog(frame)
                    == JFileChooser.APPROVE_OPTION) {

                File file = chooser.getSelectedFile();
                selectedFile[0] = file.getAbsolutePath();
                fileLabel.setText(file.getName());
            }
        });

        panel.add(title);
        panel.add(new JLabel(""));

        addField(panel, "Full Name:", nameField);
        addField(panel, "Email:", emailField);
        addField(panel, "Mobile Number:", mobileField);
        addField(panel, "Username:", usernameField);
        addField(panel, "Password:", passwordField);
        addField(panel, "Confirm Password:", confirmField);

        addField(panel, "Date of Birth:", dobPanel);
        addField(panel, "Calculated Age:", ageLabel);

        addField(panel, "ID Proof Type:", proofBox);
        addField(panel, "Demo ID Number:", proofNumberField);
        addField(panel, "Sample Document:", uploadButton);
        addField(panel, "Selected File:", fileLabel);

        JButton registerButton = new JButton("SUBMIT REGISTRATION");
        registerButton.setBackground(new Color(37, 99, 235));
        registerButton.setForeground(Color.WHITE);

        panel.add(new JLabel(""));
        panel.add(registerButton);

        Runnable calculateAge = () -> {
            try {
                int day = (int) dayBox.getSelectedItem();
                int month = (int) monthBox.getSelectedItem();
                int year = (int) yearBox.getSelectedItem();

                LocalDate dob = LocalDate.of(year, month, day);

                if (dob.isAfter(LocalDate.now())) {
                    ageLabel.setText("Invalid DOB");
                    return;
                }

                int age = Period.between(
                    dob, LocalDate.now()
                ).getYears();

                ageLabel.setText(age + " years");

            } catch (Exception ex) {
                ageLabel.setText("Invalid DOB");
            }
        };

        dayBox.addActionListener(e -> calculateAge.run());
        monthBox.addActionListener(e -> calculateAge.run());
        yearBox.addActionListener(e -> calculateAge.run());

        calculateAge.run();

        frame.add(panel);
        frame.setVisible(true);

        registerButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String mobile = mobileField.getText().trim();
            String username = usernameField.getText().trim();
            String proofNumber = proofNumberField.getText().trim();

            String password = new String(passwordField.getPassword());
            String confirm = new String(confirmField.getPassword());

            if (name.isEmpty() || email.isEmpty() ||
                mobile.isEmpty() || username.isEmpty() ||
                password.isEmpty() || proofNumber.isEmpty()) {

                JOptionPane.showMessageDialog(frame,
                    "Please fill all required fields.");
                return;
            }

            LocalDate dob;

            try {
                dob = LocalDate.of(
                    (int) yearBox.getSelectedItem(),
                    (int) monthBox.getSelectedItem(),
                    (int) dayBox.getSelectedItem()
                );
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,
                    "Please select a valid date of birth.");
                return;
            }

            if (dob.isAfter(LocalDate.now())) {
                JOptionPane.showMessageDialog(frame,
                    "Date of birth cannot be in the future.");
                return;
            }

            int age = Period.between(
                dob, LocalDate.now()
            ).getYears();

            if (age < 18) {
                JOptionPane.showMessageDialog(frame,
                    "You must be at least 18 years old.");
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(frame,
                    "Enter a valid email.");
                return;
            }

            if (!mobile.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(frame,
                    "Mobile number must contain 10 digits.");
                return;
            }

            if (password.length() < 8) {
                JOptionPane.showMessageDialog(frame,
                    "Password must contain at least 8 characters.");
                return;
            }

            if (!password.equals(confirm)) {
                JOptionPane.showMessageDialog(frame,
                    "Passwords do not match.");
                return;
            }

            if (proofBox.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(frame,
                    "Please select an ID proof type.");
                return;
            }

            if (selectedFile[0] == null) {
                JOptionPane.showMessageDialog(frame,
                    "Please select a sample document.");
                return;
            }

            String result = VoterService.registerVoter(
                name, age, email, mobile,
                username, password,
                (String) proofBox.getSelectedItem(),
                proofNumber, selectedFile[0]
            );

            // Check duplicate details
            if ("USERNAME_EXISTS".equals(result)) {
                JOptionPane.showMessageDialog(frame,
                    "This username is already registered!");
                return;
            }

            if ("EMAIL_EXISTS".equals(result)) {
                JOptionPane.showMessageDialog(frame,
                    "This email is already registered!");
                return;
            }

            if ("MOBILE_EXISTS".equals(result)) {
                JOptionPane.showMessageDialog(frame,
                    "This mobile number is already registered!");
                return;
            }

            if ("ID_PROOF_EXISTS".equals(result)) {
                JOptionPane.showMessageDialog(frame,
                    "This ID proof is already registered!");
                return;
            }

            if (result == null) {
                JOptionPane.showMessageDialog(frame,
                    "Registration could not be completed.");
                return;
            }

            JOptionPane.showMessageDialog(frame,
                "Registration Submitted Successfully!\n" +
                "Voter ID: " + result +
                "\nAge: " + age +
                "\nStatus: Pending Verification");

            frame.dispose();
            VoterLogin.showLogin();
        });
    }

    private static void addField(
            JPanel panel, String label, Component field) {

        JLabel text = new JLabel(label);
        text.setForeground(Color.WHITE);

        panel.add(text);
        panel.add(field);
    }
}