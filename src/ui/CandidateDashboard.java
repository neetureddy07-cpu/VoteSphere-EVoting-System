package ui;

import javax.swing.*;
import java.awt.*;
import model.Candidate;

public class CandidateDashboard {

    public static void showDashboard(Candidate candidate) {

        JFrame frame = new JFrame("VoteSphere - Candidate Dashboard");
        frame.setSize(850, 550);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));

        JPanel header = new JPanel();
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel("CANDIDATE DASHBOARD");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        header.add(title);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(15, 23, 42));
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(70, 50, 50, 50));

        JLabel welcome = new JLabel("Welcome, " + candidate.getName());
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Arial", Font.BOLD, 28));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel id = new JLabel("Candidate ID: " + candidate.getCandidateId());
        id.setForeground(new Color(203, 213, 225));
        id.setFont(new Font("Arial", Font.PLAIN, 18));
        id.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel party = new JLabel("Party: " + candidate.getParty());
        party.setForeground(new Color(203, 213, 225));
        party.setFont(new Font("Arial", Font.PLAIN, 18));
        party.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel status = new JLabel("Status: Approved");
        status.setForeground(new Color(34, 197, 94));
        status.setFont(new Font("Arial", Font.BOLD, 18));
        status.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton logoutButton = new JButton("LOGOUT");

        logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoutButton.setBackground(new Color(37, 99, 235));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);

        centerPanel.add(welcome);
        centerPanel.add(Box.createVerticalStrut(25));
        centerPanel.add(id);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(party);
        centerPanel.add(Box.createVerticalStrut(15));
        centerPanel.add(status);
        centerPanel.add(Box.createVerticalStrut(40));
        centerPanel.add(logoutButton);

        logoutButton.addActionListener(e -> frame.dispose());

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}