import ui.VoterLogin;
import ui.AdminLogin;
import ui.CandidateLogin;
import ui.CandidateRegistration;
import ui.VoterRegistration;

import javax.swing.*;
import java.awt.*;

public class Main {
    

    public static void main(String[] args) {
       System.out.println("MAIN STARTED"); 

        SwingUtilities.invokeLater(() -> {
            System.out.println("VOTESPHERE MAIN FILE RUNNING");

            JFrame frame = new JFrame("VoteSphere - E-Voting System");
            frame.setSize(900, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);

            // Main Background
            JPanel mainPanel = new JPanel();
            mainPanel.setBackground(new Color(15, 23, 42));
            mainPanel.setLayout(new BorderLayout());

            // Header
            JPanel header = new JPanel();
            header.setBackground(new Color(15, 23, 42));
            header.setBorder(BorderFactory.createEmptyBorder(25, 40, 15, 40));
            header.setLayout(new BorderLayout());

            JLabel logo = new JLabel("VoteSphere");
            logo.setForeground(Color.WHITE);
            logo.setFont(new Font("Arial", Font.BOLD, 28));

            JLabel tagline = new JLabel("SECURE DIGITAL VOTING");
            tagline.setForeground(new Color(148, 163, 184));
            tagline.setFont(new Font("Arial", Font.PLAIN, 12));

            header.add(logo, BorderLayout.WEST);
            header.add(tagline, BorderLayout.EAST);

            // Center Content
            JPanel centerPanel = new JPanel();
            centerPanel.setBackground(new Color(15, 23, 42));
            centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
            centerPanel.setBorder(BorderFactory.createEmptyBorder(70, 100, 30, 100));

            JLabel title = new JLabel("Your Vote, Your Voice.");
            title.setForeground(Color.WHITE);
            title.setFont(new Font("Arial", Font.BOLD, 38));
            title.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel subtitle = new JLabel("Welcome to the Online Voting Management System");
            subtitle.setForeground(new Color(203, 213, 225));
            subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
            subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel instruction = new JLabel("Choose your role to continue");
            instruction.setForeground(new Color(148, 163, 184));
            instruction.setFont(new Font("Arial", Font.PLAIN, 14));
            instruction.setAlignmentX(Component.CENTER_ALIGNMENT);

            centerPanel.add(title);
            centerPanel.add(Box.createVerticalStrut(15));
            centerPanel.add(subtitle);
            centerPanel.add(Box.createVerticalStrut(35));
            centerPanel.add(instruction);
            centerPanel.add(Box.createVerticalStrut(30));

            // Buttons
            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
            buttonPanel.setBackground(new Color(15, 23, 42));

            JButton adminButton = createButton("ADMIN");
            adminButton.addActionListener(e -> AdminLogin.showLogin());
            JButton voterButton = createButton("VOTER");

voterButton.addActionListener(e -> {

    String[] options = {"Register", "Login"};

    int choice = JOptionPane.showOptionDialog(
        null,
        "Welcome, Voter!",
        "VoteSphere",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.INFORMATION_MESSAGE,
        null,
        options,
        options[0]
    );

    if (choice == 0) {
        VoterRegistration.showRegistration();
    }
    else if (choice == 1) {
        VoterLogin.showLogin();
    }
});
            JButton candidateButton = createButton("CANDIDATE");
            candidateButton.addActionListener(e -> {

    String[] options = {"Register", "Login"};

    int choice = JOptionPane.showOptionDialog(
        null,
        "Welcome, Candidate!",
        "VoteSphere",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.INFORMATION_MESSAGE,
        null,
        options,
        options[0]
    );

    if (choice == 0) {
        CandidateRegistration.showRegistration();
    } 
    else if (choice == 1) {
        CandidateLogin.showLogin();
    }
});
            buttonPanel.add(adminButton);
            buttonPanel.add(voterButton);
            buttonPanel.add(candidateButton);

            centerPanel.add(buttonPanel);

            // Footer
            JLabel footer = new JLabel(
                "© 2026 VoteSphere | Academic Project",
                JLabel.CENTER
            );

            footer.setForeground(new Color(148, 163, 184));
            footer.setFont(new Font("Arial", Font.PLAIN, 12));
            footer.setBorder(BorderFactory.createEmptyBorder(15, 10, 20, 10));

            mainPanel.add(header, BorderLayout.NORTH);
            mainPanel.add(centerPanel, BorderLayout.CENTER);
            mainPanel.add(footer, BorderLayout.SOUTH);

            frame.add(mainPanel);
            frame.setVisible(true);
        });
    }

    // Button Design
    public static JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setPreferredSize(new Dimension(180, 55));
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setBackground(new Color(37, 99, 235));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }
}
