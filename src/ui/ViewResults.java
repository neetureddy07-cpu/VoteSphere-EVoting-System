package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

import model.Candidate;
import service.CandidateService;
import service.ElectionService;
import service.VotingService;

public class ViewResults {

    public static void showResults() {

        JFrame frame = new JFrame("VoteSphere - Election Results");
        frame.setSize(850, 550);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(15, 23, 42));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel title = new JLabel("ELECTION RESULTS", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        mainPanel.add(title, BorderLayout.NORTH);

        if (!ElectionService.isElectionEnded()) {

            JLabel message = new JLabel(
                "Results will be available after the election ends.",
                JLabel.CENTER
            );

            message.setFont(new Font("Arial", Font.BOLD, 18));
            message.setForeground(Color.WHITE);

            mainPanel.add(message, BorderLayout.CENTER);

        } else {

            String[] columns = {
                "Candidate ID", "Candidate Name", "Party", "Votes"
            };

            DefaultTableModel model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            Map<String, Integer> results = VotingService.getResults();

            int highestVotes = -1;

            for (Candidate candidate : CandidateService.getCandidates()) {

                if (candidate.isVerified()) {

                    int votes = results.getOrDefault(
                        candidate.getCandidateId(), 0
                    );

                    model.addRow(new Object[]{
                        candidate.getCandidateId(),
                        candidate.getName(),
                        candidate.getParty(),
                        votes
                    });

                    if (votes > highestVotes) {
                        highestVotes = votes;
                    }
                }
            }

            JTable table = new JTable(model);
            table.setRowHeight(30);
            table.setFont(new Font("Arial", Font.PLAIN, 14));
            table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
            );

            JScrollPane scrollPane = new JScrollPane(table);
            mainPanel.add(scrollPane, BorderLayout.CENTER);

            StringBuilder winnerText = new StringBuilder();

            int winnerCount = 0;

            for (Candidate candidate : CandidateService.getCandidates()) {

                if (candidate.isVerified()) {

                    int votes = results.getOrDefault(
                        candidate.getCandidateId(), 0
                    );

                    if (votes == highestVotes) {
                        winnerCount++;
                        winnerText.append(candidate.getName()).append("  ");
                    }
                }
            }

            JLabel announcement;

            if (highestVotes == 0) {
                announcement = new JLabel(
                    "No votes were recorded.", JLabel.CENTER
                );
            } else if (winnerCount > 1) {
                announcement = new JLabel(
                    "Election Result: TIE between " + winnerText,
                    JLabel.CENTER
                );
            } else {
                announcement = new JLabel(
                    "WINNER: " + winnerText + " | Votes: " + highestVotes,
                    JLabel.CENTER
                );
            }

            announcement.setFont(new Font("Arial", Font.BOLD, 17));
            announcement.setForeground(new Color(34, 197, 94));

            mainPanel.add(announcement, BorderLayout.SOUTH);
        }

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}