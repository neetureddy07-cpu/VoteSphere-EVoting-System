package ui;

import javax.swing.*;
import java.awt.*;
import model.Voter;

public class VoterDashboard {

    public static void showDashboard(Voter voter) {

        JFrame frame = new JFrame("VoteSphere - Voter Dashboard");
        frame.setSize(850, 550);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));

        JPanel header = new JPanel();
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("VOTER DASHBOARD");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        header.add(title);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(15, 23, 42));
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(60, 50, 50, 50));

        JLabel welcome = new JLabel("Welcome, " + voter.getName());
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Arial", Font.BOLD, 27));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel id = new JLabel("Voter ID: " + voter.getVoterId());
        id.setForeground(new Color(203, 213, 225));
        id.setFont(new Font("Arial", Font.PLAIN, 18));
        id.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel status = new JLabel(
            voter.hasVoted() ? "Voting Status: Vote Submitted"
                              : "Voting Status: Not Voted Yet"
        );
        status.setForeground(new Color(34, 197, 94));
        status.setFont(new Font("Arial", Font.BOLD, 18));
        status.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton voteButton = new JButton("CAST YOUR VOTE");
        JButton logoutButton = new JButton("LOGOUT");

        voteButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        voteButton.setBackground(new Color(37, 99, 235));
        voteButton.setForeground(Color.WHITE);

        logoutButton.setBackground(new Color(71, 85, 105));
        logoutButton.setForeground(Color.WHITE);

        centerPanel.add(welcome);
        centerPanel.add(Box.createVerticalStrut(25));
        centerPanel.add(id);
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(status);
        centerPanel.add(Box.createVerticalStrut(40));
        centerPanel.add(voteButton);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(logoutButton);

        voteButton.addActionListener(e -> {

    VotingWindow.showVotingWindow(voter);

    // Update dashboard after voting
    if (voter.hasVoted()) {

        status.setText("Voting Status: Vote Submitted");
        voteButton.setEnabled(false);

    }
});

        logoutButton.addActionListener(e -> frame.dispose());

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}