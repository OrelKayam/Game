package org.example;

import java.awt.*;

public abstract class GameObject {
    protected int x;
    protected int y;
    protected int width;
    protected int height;

    // בנאי (Constructor) של מחלקת העל
    public GameObject(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // פונקציה ציור אבסטרקטית - כל יורש (מכונית, כדור אש) יצייר את עצמו אחרת
    public abstract void draw(Graphics g);

    // פונקציה קריטית לזיהוי התנגשויות - מחזירה את המלבן שעוטף את האובייקט
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}