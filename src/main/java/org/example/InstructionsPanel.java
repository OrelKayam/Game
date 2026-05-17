package org.example;

import javax.swing.*;
import java.awt.*;

public class InstructionsPanel extends JPanel {
    public InstructionsPanel(Main mainFrame) {
        this.setBounds(0, 0, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
        this.setBackground(new Color(52, 73, 94));
        this.setLayout(null);

        JLabel title = new JLabel("HOW TO PLAY", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.YELLOW);
        title.setBounds(0, 50, Main.WINDOW_WIDTH, 60);
        this.add(title);

        // אזור טקסט להוראות (נוח יותר מרשימת Labels)
        JTextArea instructions = new JTextArea();
        instructions.setText(
                "CONTROLS:\n" +
                        "- W, A, S, D: Move the Car\n" +
                        "- MOUSE CLICK: Shoot precisely towards cursor\n" +
                        "- SPACE BAR: Special Radial Attack (5s Cooldown)\n" +
                        "- ESC: Pause / Resume Game\n\n" +
                        "MISSION:\n" +
                        "- Destroy GREEN targets to gain +5 seconds.\n" +
                        "- Survival time is your SCORE.\n" +
                        "- CAUTION: Do NOT crash into targets!\n" +
                        "- Game ends when time runs out or if you crash."
        );
        instructions.setFont(new Font("Consolas", Font.PLAIN, 22));
        instructions.setForeground(Color.WHITE);
        instructions.setOpaque(false);
        instructions.setEditable(false);
        instructions.setBounds(100, 130, Main.WINDOW_WIDTH - 200, 400);
        this.add(instructions);

        // כפתור חזרה לתפריט
        JButton backButton = new JButton("BACK TO MENU");
        backButton.setBounds(Main.WINDOW_WIDTH / 2 - 100, 550, 200, 50);
        backButton.addActionListener(e -> mainFrame.showMenu());
        this.add(backButton);
    }
}