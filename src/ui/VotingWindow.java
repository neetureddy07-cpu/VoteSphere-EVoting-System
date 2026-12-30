package ui;

import javax.swing.*;
import java.awt.*;

import model.Voter;
import model.Candidate;
import service.CandidateService;
import service.VotingService;
import service.ElectionService;

public class VotingWindow {

    public static void showVotingWindow(Voter voter) {

        JFrame frame = new JFrame("VoteSphere - Cast Your Vote");
        frame.setSize(600, 450);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(15, 23, 42));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        JLabel title = new JLabel("CAST YOUR VOTE");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcome = new JLabel("Welcome, " + voter.getName());
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Arial", Font.PLAIN, 17));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel instruction = new JLabel("Select your preferred candidate:");
        instruction.setForeground(Color.WHITE);
        instruction.setAlignmentX(Component.CENTER_ALIGNMENT);

        JComboBox<Candidate> candidateBox = new JComboBox<>();

        candidateBox.setMaximumSize(new Dimension(400, 40));

        for (Candidate candidate : CandidateService.getCandidates()) {
            if (candidate.isVerified()) {
                candidateBox.addItem(candidate);
            }
        }

        candidateBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof Candidate) {
                    Candidate c = (Candidate) value;
                    setText(c.getName() + " - " + c.getParty());
                }

                return this;
            }
        });

        JButton voteButton = new JButton("SUBMIT VOTE");
        voteButton.setBackground(new Color(37, 99, 235));
        voteButton.setForeground(Color.WHITE);
        voteButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(welcome);
        panel.add(Box.createVerticalStrut(35));
        panel.add(instruction);
        panel.add(Box.createVerticalStrut(15));
        panel.add(candidateBox);
        panel.add(Box.createVerticalStrut(35));
        panel.add(voteButton);

        voteButton.addActionListener(e -> {

            Candidate selected =
                (Candidate) candidateBox.getSelectedItem();

            if (selected == null) {
                JOptionPane.showMessageDialog(frame,
                    "No approved candidates available.");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                frame,
                "Are you sure you want to submit your vote?",
                "Confirm Vote",
                JOptionPane.YES_NO_OPTION
            );

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }

            String result = VotingService.castVote(
                voter, selected.getCandidateId()
            );

            if ("SUCCESS".equals(result)) {

                JOptionPane.showMessageDialog(frame,
                    "Your vote has been submitted successfully!");

                frame.dispose();

            } else if ("ALREADY_VOTED".equals(result)) {

                JOptionPane.showMessageDialog(frame,
                    "You have already voted!");

            } else if ("ELECTION_NOT_ACTIVE".equals(result)) {

                JOptionPane.showMessageDialog(frame,
                    "The election is not currently active.");

            } else {

                JOptionPane.showMessageDialog(frame,
                    "Unable to submit vote: " + result);
            }
        });

        frame.add(panel);
        frame.setVisible(true);

        if (!ElectionService.isElectionActive()) {
            voteButton.setEnabled(false);

            JOptionPane.showMessageDialog(frame,
                "The election has not started yet.");
        }

        if (voter.hasVoted()) {
            voteButton.setEnabled(false);

            JOptionPane.showMessageDialog(frame,
                "You have already voted!");
        }

        if (candidateBox.getItemCount() == 0) {
            voteButton.setEnabled(false);

            JOptionPane.showMessageDialog(frame,
                "No approved candidates available.");
        }
    }
}