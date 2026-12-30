package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Candidate;
import service.CandidateService;

public class CandidateManagement {

    public static void showWindow() {

        JFrame frame = new JFrame("VoteSphere - Manage Candidates");
        frame.setSize(950, 550);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(15, 23, 42));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel title = new JLabel("MANAGE CANDIDATES");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        panel.add(title, BorderLayout.NORTH);

        String[] columns = {
            "Candidate ID", "Name", "Party", "Status"
        };

        DefaultTableModel tableModel =
            new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        for (Candidate candidate : CandidateService.getCandidates()) {
            tableModel.addRow(new Object[] {
                candidate.getCandidateId(),
                candidate.getName(),
                candidate.getParty(),
                candidate.isVerified() ? "Approved" : "Pending"
            });
        }

        JTable table = new JTable(tableModel);
        table.setRowHeight(30);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton approve = new JButton("APPROVE");
        JButton reject = new JButton("REJECT");
        JButton close = new JButton("CLOSE");

        buttons.add(approve);
        buttons.add(reject);
        buttons.add(close);

        panel.add(buttons, BorderLayout.SOUTH);

        approve.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Select a candidate.");
                return;
            }

            String id = tableModel.getValueAt(row, 0).toString();

            CandidateService.approveCandidate(id);
            tableModel.setValueAt("Approved", row, 3);

            JOptionPane.showMessageDialog(frame, "Candidate approved!");
        });

        reject.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Select a candidate.");
                return;
            }

            String id = tableModel.getValueAt(row, 0).toString();

            CandidateService.rejectCandidate(id);
            tableModel.removeRow(row);

            JOptionPane.showMessageDialog(frame, "Candidate rejected.");
        });

        close.addActionListener(e -> frame.dispose());

        frame.add(panel);
        frame.setVisible(true);
    }
}