package org.example;

import javax.swing.*;

//התוספות שבחרתי מהרשימה זה:
//הטמעת מערכת ניקוד למעקב אחר התקדמות השחקנים
//עיצוב מספר רמות של קושי הולך וגובר
//הטמעת פונקציונליות הפסקה/המשך כדי לאפשר לשחקנים לקחת הפסקות

public class Main extends JFrame { // הפכנו את Main עצמו ל-JFrame לניהול נוח
    public static final int WINDOW_WIDTH = 1280;
    public static final int WINDOW_HEIGHT = 720;

    private MenuPanel menuPanel;
    private InstructionsPanel instructionsPanel;
    private GamePanel gamePanel;

    // המשתנה שישמור את השיא האישי לאורך הסשן
    private int bestScore = 0;

    public Main() {
        this.setTitle("Car Survival Shooter");
        this.setLayout(null);
        this.setResizable(false);
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // יצירת הפאנלים מראש (חוץ מהמשחק שנוצר רק כשמתחילים)
        menuPanel = new MenuPanel(this);
        instructionsPanel = new InstructionsPanel(this);

        // מציג את התפריט בהתחלה
        showMenu();

        this.setVisible(true);
    }

    // פונקציה לקבלת השיא הנוכחי
    public int getBestScore() {
        return bestScore;
    }

    // פונקציה שמעדכנת את השיא רק אם הציון החדש גבוה יותר
    public void updateBestScore(int currentScore) {
        if (currentScore > bestScore) {
            bestScore = currentScore;
        }
    }

    public void showMenu() {
        getContentPane().removeAll(); // מנקה את המסך הנוכחי
        this.add(menuPanel);
        repaint();
        validate();
    }

    public void showInstructions() {
        getContentPane().removeAll();
        this.add(instructionsPanel);
        repaint();
        validate();
    }

    public void showGame() {
        getContentPane().removeAll();
        // שלחנו את this כדי שהפאנל יוכל לקרוא לפונקציות המעבר שוב
        gamePanel = new GamePanel(this);
        this.add(gamePanel);
        gamePanel.requestFocusInWindow();
        repaint();
        validate();
    }

    public static void main(String[] args) {
        // מפעיל את הקונסטרקטור של Main
        new Main();
    }
}