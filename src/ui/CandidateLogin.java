package ui;

import javax.swing.*;
import java.awt.*;
import model.Candidate;
import service.CandidateService;

public class CandidateLogin {

    public static void showLogin() {

        JFrame frame = new JFrame("VoteSphere - Candidate Login");
        frame.setSize(450, 350);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(new Color(15, 23, 42));

        JLabel title = new JLabel("CANDIDATE LOGIN");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        usernameLabel.setForeground(Color.WHITE);
        passwordLabel.setForeground(Color.WHITE);

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JButton loginButton = new JButton("LOGIN");
        JButton closeButton = new JButton("CLOSE");

        panel.add(title);
        panel.add(new JLabel(""));
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(closeButton);

        loginButton.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            for (Candidate candidate : CandidateService.getCandidates()) {

                if (candidate.getUsername().equals(username)
                        && candidate.getPassword().equals(password)) {

                    if (!candidate.isVerified()) {
                        JOptionPane.showMessageDialog(frame,
                            "Your account is waiting for admin approval.");
                        return;
                    }

                    JOptionPane.showMessageDialog(frame,
                        "Login Successful!\nWelcome " + candidate.getName()
                        + "\nCandidate ID: " + candidate.getCandidateId());

                    frame.dispose();
                    CandidateDashboard.showDashboard(candidate);
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame,
                "Invalid username or password.");
        });

        closeButton.addActionListener(e -> frame.dispose());

        frame.add(panel);
        frame.setVisible(true);
    }
}