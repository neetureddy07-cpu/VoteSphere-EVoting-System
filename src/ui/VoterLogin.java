package ui;

import javax.swing.*;
import java.awt.*;
import service.VoterService;
import model.Voter;

public class VoterLogin {

    public static void showLogin() {

        JFrame frame = new JFrame("VoteSphere - Voter Login");
        frame.setSize(450, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(0, 1, 12, 12));
        panel.setBackground(new Color(15, 23, 42));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        JLabel title = new JLabel("VOTER LOGIN", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        usernameLabel.setForeground(Color.WHITE);
        passwordLabel.setForeground(Color.WHITE);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBackground(new Color(37, 99, 235));
        loginButton.setForeground(Color.WHITE);

        panel.add(title);
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);

        frame.add(panel);
        frame.setVisible(true);

        loginButton.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                    "Please enter username and password.");
                return;
            }

            Voter loggedInVoter = null;

            for (Voter voter : VoterService.getVoters()) {

                if (voter.getUsername().equals(username) &&
                    voter.getPassword().equals(password)) {

                    loggedInVoter = voter;
                    break;
                }
            }

            if (loggedInVoter == null) {
                JOptionPane.showMessageDialog(frame,
                    "Invalid username or password.");
                return;
            }

            if (!loggedInVoter.isVerified()) {
                JOptionPane.showMessageDialog(frame,
                    "Your registration is pending admin approval.");
                return;
            }

            JOptionPane.showMessageDialog(frame,
    "Login Successful!\nWelcome, "
    + loggedInVoter.getName());

frame.dispose();

VoterDashboard.showDashboard(loggedInVoter);
        });
    }
}