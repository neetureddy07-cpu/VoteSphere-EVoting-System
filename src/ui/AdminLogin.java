package ui;
import ui.AdminDashboard;
import javax.swing.*;
import java.awt.*;

public class AdminLogin {

    public static void showLogin() {

        JFrame frame = new JFrame("VoteSphere - Admin Login");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(35, 50, 35, 50));

        JLabel title = new JLabel("ADMIN LOGIN", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Sign in to manage the election",
            JLabel.CENTER
        );
        subtitle.setForeground(new Color(148, 163, 184));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel formPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        formPanel.setBackground(new Color(30, 41, 59));
        formPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setForeground(Color.WHITE);

        JTextField usernameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setForeground(Color.WHITE);

        JPasswordField passwordField = new JPasswordField();

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBackground(new Color(37, 99, 235));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setFocusPainted(false);

        loginButton.addActionListener(e -> {

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (username.equals("admin") && password.equals("admin123")) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Login Successful!"
                );

                frame.dispose();
                AdminDashboard.showDashboard();

            } else {

                JOptionPane.showMessageDialog(
                    frame,
                    "Invalid Username or Password!"
                );
            }
        });

        formPanel.add(usernameLabel);
        formPanel.add(usernameField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);
        formPanel.add(loginButton);

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        headingPanel.setBackground(new Color(15, 23, 42));
        headingPanel.add(title);
        headingPanel.add(subtitle);

        mainPanel.add(headingPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}