package ui;

import javax.swing.*;
import java.awt.*;
import model.Candidate;
import service.CandidateService;

public class CandidateRegistration {

public static void showRegistration() {
    try {
        System.out.println("Candidate Registration started");

        JFrame frame = new JFrame("VoteSphere - Candidate Registration");
        frame.setSize(550, 550);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(new Color(15, 23, 42));

        JLabel title = new JLabel("CANDIDATE REGISTRATION");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 21));

        JLabel nameLabel = new JLabel("Full Name:");
        JTextField nameField = new JTextField();

        JLabel partyLabel = new JLabel("Party Name:");
        JTextField partyField = new JTextField();

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        JButton registerButton = new JButton("REGISTER");
        JButton closeButton = new JButton("CLOSE");

        JLabel[] labels = {
            nameLabel, partyLabel, usernameLabel, passwordLabel
        };

        for (JLabel label : labels) {
            label.setForeground(Color.WHITE);
        }

        panel.add(title);
        panel.add(new JLabel(""));

        panel.add(nameLabel);
        panel.add(nameField);

        panel.add(partyLabel);
        panel.add(partyField);

        panel.add(usernameLabel);
        panel.add(usernameField);

        panel.add(passwordLabel);
        panel.add(passwordField);

        panel.add(registerButton);
        panel.add(closeButton);

        registerButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String party = partyField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (name.isEmpty() || party.isEmpty()
                    || username.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(frame,
                    "Please fill all fields.");
                return;
            }

            String candidateId = CandidateService.generateCandidateId();

            Candidate candidate = new Candidate(
                candidateId, name, party, username, password
            );

            CandidateService.addCandidate(candidate);

            JOptionPane.showMessageDialog(frame,
                "Registration successful!\nCandidate ID: " + candidateId
                + "\nStatus: Pending Admin Approval");

            frame.dispose();
        });

        closeButton.addActionListener(e -> frame.dispose());

        frame.add(panel);
        frame.setVisible(true);
System.out.println("Candidate Registration window opened");

    } catch (Throwable ex) {
        ex.printStackTrace();

        JOptionPane.showMessageDialog(
            null,
            ex.toString(),
            "Registration Error",
            JOptionPane.ERROR_MESSAGE
        );
    }
}
}