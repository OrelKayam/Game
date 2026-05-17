package org.example;

import java.awt.*;
import java.util.Random;

public class Target extends GameObject {
    private int health = 3;
    private int timeBonus = 5;
    private int dx, dy;
    private int speed; // משתנה חדש למהירות

    // הוספנו את currentScore כפרמטר כדי לדעת מה רמת הקושי
    public Target(int x, int y, int currentScore) {
        super(x, y, 40, 40);

        // --- מערכת רמת קושי ---
        // המהירות הבסיסית היא 1. על כל 10 שניות ששרדנו, המהירות עולה ב-1.
        this.speed = 1 + (currentScore / 10);

        // הגבלת המהירות המקסימלית ל-5 כדי שזה לא יהיה בלתי אפשרי
        if (this.speed > 5) {
            this.speed = 5;
        }

        Random rand = new Random();
        // הגרלת כיוון (-1, 0, או 1) והכפלה במהירות המחושבת
        dx = (rand.nextInt(3) - 1) * speed;
        dy = (rand.nextInt(3) - 1) * speed;

        // מוודא שהמטרה תמיד תזוז ולא תעמוד במקום
        if (dx == 0 && dy == 0) dx = speed;
    }

    public void move() {
        x += dx;
        y += dy;

        // התנגשות משופרת עם הקירות - מבטיח שהמטרה לא תברח החוצה
        if (x <= 0) {
            x = 0;
            dx = -dx;
        }
        if (x >= Main.WINDOW_WIDTH - width) {
            x = Main.WINDOW_WIDTH - width;
            dx = -dx;
        }
        if (y <= 0) {
            y = 0;
            dy = -dy;
        }
        if (y >= Main.WINDOW_HEIGHT - height) {
            y = Main.WINDOW_HEIGHT - height;
            dy = -dy;
        }
    }

    public void hit() { health--; }
    public int getHealth() { return health; }
    public int getTimeBonus() { return timeBonus; }

    @Override
    public void draw(Graphics g) {
        if (health == 3) g.setColor(Color.GREEN);
        else if (health == 2) g.setColor(Color.YELLOW);
        else if (health == 1) g.setColor(Color.RED);

        g.fillRect(x, y, width, height);

        g.setColor(Color.BLACK);
        g.drawRect(x, y, width, height);
    }
}