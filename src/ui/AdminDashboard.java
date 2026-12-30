package ui;
import ui.Statistics;
import ui.ViewResults;
import ui.CandidateManagement;
import ui.VoterVerification;
import ui.ElectionManagement;
import javax.swing.*;
import java.awt.*;

public class AdminDashboard {

    public static void showDashboard() {

        JFrame frame = new JFrame("VoteSphere - Admin Dashboard");
        frame.setSize(950, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(15, 23, 42));

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 600));
        sidebar.setBackground(new Color(30, 41, 59));
        sidebar.setLayout(new GridLayout(7, 1, 5, 10));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 25, 15));

        JLabel logo = new JLabel("VoteSphere");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 24));

        JButton votersButton = new JButton("Manage Voters");

        votersButton.addActionListener(e -> {
    VoterVerification.showVerification();
    System.out.println("Voter verification window opened");
});
        JButton candidatesButton = new JButton("Manage Candidates");
        candidatesButton.addActionListener(e -> {
    CandidateManagement.showWindow();
    System.out.println("Candidate management window opened");
});
        JButton electionButton = new JButton("Election Management");
        electionButton.addActionListener(
        e -> ElectionManagement.showWindow()
        );
        JButton resultsButton = new JButton("View Results");
        resultsButton.addActionListener(e -> {
    ViewResults.showResults();
});
        JButton statisticsButton = new JButton("Statistics");
        statisticsButton.addActionListener(e -> {
    Statistics.showStatistics();
});
        JButton logoutButton = new JButton("Logout");

        sidebar.add(logo);
        sidebar.add(votersButton);
        sidebar.add(candidatesButton);
        sidebar.add(electionButton);
        sidebar.add(resultsButton);
        sidebar.add(statisticsButton);
        sidebar.add(logoutButton);

        // Main Content
        JPanel content = new JPanel();
        content.setBackground(new Color(15, 23, 42));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(50, 40, 40, 40));

        JLabel welcome = new JLabel("Welcome, Administrator!");
        welcome.setFont(new Font("Arial", Font.BOLD, 30));
        welcome.setForeground(Color.WHITE);

        JLabel description = new JLabel(
            "Manage voters, candidates and election activities."
        );
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(new Color(148, 163, 184));

        content.add(welcome);
        content.add(Box.createVerticalStrut(15));
        content.add(description);

        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(content, BorderLayout.CENTER);

        // Logout
        logoutButton.addActionListener(e -> frame.dispose());

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}