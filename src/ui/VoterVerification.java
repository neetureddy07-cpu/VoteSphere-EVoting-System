package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Voter;
import service.VoterService;

public class VoterVerification {

    public static void showVerification() {

        JFrame frame = new JFrame("VoteSphere - Voter Verification");
        frame.setSize(1000, 550);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(15, 23, 42));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel title = new JLabel("VOTER VERIFICATION");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        mainPanel.add(title, BorderLayout.NORTH);

        String[] columns = {
            "Voter ID", "Name", "Age", "Email",
            "Mobile", "Proof Type", "Proof Number", "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Voter voter : VoterService.getVoters()) {

            String status = voter.isVerified()
                ? "Approved" : "Pending";

            model.addRow(new Object[] {
                voter.getVoterId(),
                voter.getName(),
                voter.getAge(),
                voter.getEmail(),
                voter.getMobile(),
                voter.getIdProofType(),
                voter.getIdProofNumber(),
                status
            });
        }

        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 20, 10)
        );

        JButton approveButton = new JButton("APPROVE");
        JButton rejectButton = new JButton("REJECT");
        JButton closeButton = new JButton("CLOSE");

        approveButton.setBackground(new Color(22, 163, 74));
        approveButton.setForeground(Color.WHITE);

        rejectButton.setBackground(new Color(220, 38, 38));
        rejectButton.setForeground(Color.WHITE);

        closeButton.setBackground(new Color(71, 85, 105));
        closeButton.setForeground(Color.WHITE);

        buttonPanel.add(approveButton);
        buttonPanel.add(rejectButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);

        approveButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame,
                    "Please select a voter.");
                return;
            }

            String status = model.getValueAt(row, 7).toString();

            if (status.equals("Approved")) {
                JOptionPane.showMessageDialog(frame,
                    "This voter is already approved.");
                return;
            }

            String voterId = model.getValueAt(row, 0).toString();

            int choice = JOptionPane.showConfirmDialog(
                frame,
                "Approve this voter?",
                "Confirm Approval",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                VoterService.approveVoter(voterId);
                model.setValueAt("Approved", row, 7);

                JOptionPane.showMessageDialog(frame,
                    "Voter approved successfully!");
            }
        });

        rejectButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame,
                    "Please select a voter.");
                return;
            }

            String voterId = model.getValueAt(row, 0).toString();

            int choice = JOptionPane.showConfirmDialog(
                frame,
                "Reject this voter registration?",
                "Confirm Rejection",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                VoterService.rejectVoter(voterId);
                model.removeRow(row);

                JOptionPane.showMessageDialog(frame,
                    "Voter registration rejected.");
            }
        });

        closeButton.addActionListener(e -> frame.dispose());
    }
}