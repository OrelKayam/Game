package org.example;

import java.awt.*;

public class Bullet extends GameObject {
    // אנחנו שומרים את המיקום המדויק כ-double כדי שהתנועה בזווית תהיה מדויקת
    private double exactX, exactY;
    private double dx, dy;
    private int speed = 12; // מהירות הכדור

    public Bullet(int startX, int startY, double angle) {
        super(startX, startY, 8, 8); // כדור בגודל 8x8 פיקסלים
        this.exactX = startX;
        this.exactY = startY;

        // חישוב וקטור התנועה לפי הזווית
        this.dx = Math.cos(angle) * speed;
        this.dy = Math.sin(angle) * speed;
    }

    public void move() {
        exactX += dx;
        exactY += dy;
        // עדכון המיקום במחלקת האב (GameObject) כדי שהציור וההתנגשויות יעבדו
        this.x = (int) exactX;
        this.y = (int) exactY;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x, y, width, height); // נצייר את הכדור כעיגול אדום
    }

    // פונקציה שבודקת אם הכדור יצא מהמסך (חשוב כדי למחוק אותו ולא להעמיס על הזיכרון)
    public boolean isOffScreen() {
        return x < 0 || x > Main.WINDOW_WIDTH || y < 0 || y > Main.WINDOW_HEIGHT;
    }
}