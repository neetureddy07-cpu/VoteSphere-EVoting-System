package ui;

import javax.swing.*;
import java.awt.*;

import model.Voter;
import model.Candidate;
import service.VoterService;
import service.CandidateService;

public class Statistics {

    public static void showStatistics() {

        JFrame frame = new JFrame("VoteSphere - Election Statistics");
        frame.setSize(850, 550);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(new Color(15, 23, 42));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel title = new JLabel(
            "ELECTION STATISTICS", JLabel.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        mainPanel.add(title, BorderLayout.NORTH);

        int totalVoters = VoterService.getVoters().size();
        int approvedVoters = 0;
        int pendingVoters = 0;
        int totalVotes = 0;

        for (Voter voter : VoterService.getVoters()) {

            if (voter.isVerified()) {
                approvedVoters++;
            } else {
                pendingVoters++;
            }

            if (voter.hasVoted()) {
                totalVotes++;
            }
        }

        int totalCandidates = CandidateService.getCandidates().size();
        int approvedCandidates = 0;
        int pendingCandidates = 0;

        for (Candidate candidate : CandidateService.getCandidates()) {

            if (candidate.isVerified()) {
                approvedCandidates++;
            } else {
                pendingCandidates++;
            }
        }

        double participation = 0;

        if (approvedVoters > 0) {
            participation =
                (totalVotes * 100.0) / approvedVoters;
        }

        JPanel cardsPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        cardsPanel.setOpaque(false);

        addCard(cardsPanel, "Total Registered Voters", totalVoters);
        addCard(cardsPanel, "Approved Voters", approvedVoters);
        addCard(cardsPanel, "Pending Voters", pendingVoters);
        addCard(cardsPanel, "Total Candidates", totalCandidates);
        addCard(cardsPanel, "Approved Candidates", approvedCandidates);
        addCard(cardsPanel, "Pending Candidates", pendingCandidates);

        mainPanel.add(cardsPanel, BorderLayout.CENTER);

        JLabel voteInfo = new JLabel(
            "Total Votes Cast: " + totalVotes
            + "       |       Voting Participation: "
            + String.format("%.2f", participation) + "%",
            JLabel.CENTER
        );

        voteInfo.setFont(new Font("Arial", Font.BOLD, 17));
        voteInfo.setForeground(new Color(34, 197, 94));

        mainPanel.add(voteInfo, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private static void addCard(
        JPanel panel, String heading, int value
    ) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));

        card.setBackground(new Color(30, 41, 59));
        card.setBorder(
            BorderFactory.createLineBorder(
                new Color(71, 85, 105), 1
            )
        );

        JLabel headingLabel = new JLabel(
            heading, JLabel.CENTER
        );

        headingLabel.setForeground(Color.WHITE);
        headingLabel.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        JLabel valueLabel = new JLabel(
            String.valueOf(value), JLabel.CENTER
        );

        valueLabel.setForeground(new Color(56, 189, 248));
        valueLabel.setFont(
            new Font("Arial", Font.BOLD, 30)
        );

        card.add(headingLabel);
        card.add(valueLabel);

        panel.add(card);
    }
}