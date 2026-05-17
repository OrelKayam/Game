package org.example;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    public MenuPanel(Main mainFrame) {
        this.setBounds(0, 0, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
        this.setBackground(new Color(44, 62, 80)); // צבע רקע כהה ומרשים
        this.setLayout(null);

        // כותרת המשחק
        JLabel title = new JLabel("CAR SURVIVAL SHOOTER", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 50));
        title.setForeground(Color.WHITE);
        title.setBounds(0, 100, Main.WINDOW_WIDTH, 100);
        this.add(title);

        // כפתור התחלה
        JButton startButton = new JButton("START GAME");
        startButton.setBounds(Main.WINDOW_WIDTH / 2 - 100, 300, 200, 50);
        startButton.setFont(new Font("Arial", Font.BOLD, 20));
        startButton.addActionListener(e -> mainFrame.showGame());
        this.add(startButton);

        // כפתור הוראות
        JButton infoButton = new JButton("INSTRUCTIONS");
        infoButton.setBounds(Main.WINDOW_WIDTH / 2 - 100, 380, 200, 50);
        infoButton.setFont(new Font("Arial", Font.BOLD, 20));
        infoButton.addActionListener(e -> mainFrame.showInstructions());
        this.add(infoButton);
    }
}