package Chrono;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChronoInterface extends JFrame {
    private JLabel timeLabel;
    private Chrono chrono;
    private JButton startButton, pauseButton, stopButton;

    private Timer updateTimer;

    public ChronoInterface() {
        setTitle("Chronomètre");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        timeLabel = new JLabel("00:00:00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 48));
        timeLabel.setForeground(new Color(0, 100, 0));
        timeLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2, true));
        timeLabel.setOpaque(true);
        timeLabel.setBackground(new Color(240, 255, 240));

        mainPanel.add(timeLabel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3, 10, 0));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        startButton = new JButton("Démarrer");
        startButton.setFont(new Font("Arial", Font.BOLD, 14));
        startButton.setForeground(Color.WHITE);
        startButton.setBackground(new Color(0, 150, 0));
        startButton.setFocusPainted(false);

        pauseButton = new JButton("Pause");
        pauseButton.setFont(new Font("Arial", Font.BOLD, 14));
        pauseButton.setForeground(Color.WHITE);
        pauseButton.setBackground(new Color(200, 150, 0));
        pauseButton.setFocusPainted(false);

        stopButton = new JButton("Arrêt");
        stopButton.setFont(new Font("Arial", Font.BOLD, 14));
        stopButton.setForeground(Color.WHITE);
        stopButton.setBackground(new Color(200, 0, 0));
        stopButton.setFocusPainted(false);

        updateTimer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateDisplay();
            }
        });
        updateTimer.start();

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startChrono();
            }
        });

        pauseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pauseChrono();
            }
        });

        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stopChrono();
            }
        });

        pauseButton.setEnabled(false);
        buttonPanel.add(startButton);
        buttonPanel.add(pauseButton);
        buttonPanel.add(stopButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        chrono = new Chrono();
        chrono.start();
    }

    public void startChrono() {
        chrono.startChrono();
        startButton.setEnabled(false);
        pauseButton.setEnabled(true);
        stopButton.setEnabled(true);
    }

    public void pauseChrono() {
        if (!chrono.isPaused()) {
            chrono.pauseChrono();
            startButton.setEnabled(true);
            pauseButton.setEnabled(false);
        }
    }

    public void stopChrono() {
        chrono.stopChrono();
        startButton.setEnabled(true);
        pauseButton.setEnabled(false);
        pauseButton.setText("Pause");
        updateDisplay();
    }

    public void updateDisplay() {
        if (chrono != null) {
            timeLabel.setText(chrono.getTimeAsString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChronoInterface chronoInterface = new ChronoInterface();
            chronoInterface.setVisible(true);
        });
    }
}