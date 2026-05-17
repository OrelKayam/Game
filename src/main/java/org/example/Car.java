package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.net.URL;

public class Car extends GameObject {
    private int speed = 5;
    private double angle = 0;
    private Image carImage;

    public Car(int x, int y) {
        // שיניתי את המידות ל-100 על 40 כדי להתאים למכונית ארוכה.
        // תרגיש חופשי לשחק עם המספרים האלה (למשל 80 על 35) עד שזה ייראה מושלם.
        super(x, y, 60, 60);

        try {
            URL imageURL = getClass().getResource("/car.png");
            if (imageURL != null) {
                ImageIcon icon = new ImageIcon(imageURL);
                // כאן הקסם: אנחנו מקטינים את התמונה באיכות גבוהה (SCALE_SMOOTH) מראש!
                carImage = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            } else {
                System.err.println("Error: Could not find /car.png in resources folder!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void move(int dx, int dy) {
        x += dx * speed;
        y += dy * speed;

        if (dx != 0 || dy != 0) {
            angle = Math.atan2(dy, dx);
        }

        if (x < 0) x = 0;
        if (x > Main.WINDOW_WIDTH - width) x = Main.WINDOW_WIDTH - width;
        if (y < 0) y = 0;
        if (y > Main.WINDOW_HEIGHT - height) y = Main.WINDOW_HEIGHT - height;
    }

    public double getAngle() {
        return angle;
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        AffineTransform oldTransform = g2d.getTransform();

        g2d.translate(x + width / 2.0, y + height / 2.0);
        g2d.rotate(angle);
        g2d.translate(-(x + width / 2.0), -(y + height / 2.0));

        if (carImage != null) {
            // עכשיו התמונה מצוירת בצורה חלקה
            g2d.drawImage(carImage, x, y, null);
        } else {
            g2d.setColor(Color.BLUE);
            g2d.fillRect(x, y, width, height);
            g2d.setColor(Color.BLACK);
            g2d.fillRect(x + width - 10, y + 10, 10, 20);
        }

        g2d.setTransform(oldTransform);
    }
}