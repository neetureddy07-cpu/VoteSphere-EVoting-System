package ui;

import javax.swing.*;
import java.awt.*;
import service.ElectionService;

public class ElectionManagement {

    public static void showWindow() {

        JFrame frame = new JFrame("Election Management");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(15, 23, 42));
        panel.setLayout(new GridLayout(5, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(35, 40, 35, 40));

        JLabel title = new JLabel("ELECTION MANAGEMENT", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel status = new JLabel("", JLabel.CENTER);
        status.setForeground(Color.WHITE);
        status.setFont(new Font("Arial", Font.BOLD, 16));

        JButton startButton = new JButton("START ELECTION");
        JButton endButton = new JButton("END ELECTION");
        JButton closeButton = new JButton("CLOSE");

        startButton.addActionListener(e -> {

            if (ElectionService.isElectionActive()) {
                JOptionPane.showMessageDialog(frame, "Election is already active!");
            } else if (ElectionService.isElectionEnded()) {
                JOptionPane.showMessageDialog(frame, "Election has already ended!");
            } else {
                ElectionService.startElection();
                JOptionPane.showMessageDialog(frame, "Election Started!");
            }

            updateStatus(status);
        });

        endButton.addActionListener(e -> {

            if (ElectionService.isElectionActive()) {
                ElectionService.endElection();
                JOptionPane.showMessageDialog(frame, "Election Ended!");
            } else {
                JOptionPane.showMessageDialog(frame, "No active election!");
            }

            updateStatus(status);
        });

        closeButton.addActionListener(e -> frame.dispose());

        updateStatus(status);

        panel.add(title);
        panel.add(status);
        panel.add(startButton);
        panel.add(endButton);
        panel.add(closeButton);

        frame.add(panel);
        frame.setVisible(true);
    }

    private static void updateStatus(JLabel status) {

        if (ElectionService.isElectionActive()) {
            status.setText("Status: ELECTION ACTIVE");
        } else if (ElectionService.isElectionEnded()) {
            status.setText("Status: ELECTION ENDED");
        } else {
            status.setText("Status: NOT STARTED");
        }
    }
}