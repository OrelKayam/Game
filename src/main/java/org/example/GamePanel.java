package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class GamePanel extends JPanel implements Runnable {
    private Main mainFrame; // שמירת רפרנס למיין
    private Car player;
    private boolean isRunning = true;
    private Thread gameThread;

    private boolean wPressed = false, sPressed = false, aPressed = false, dPressed = false;
    private CopyOnWriteArrayList<Bullet> bullets = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<Target> targets = new CopyOnWriteArrayList<>();

    private int timeLeft = 30;
    private int survivalScore = 0;
    private long lastSecondTime;
    private boolean isGameOver = false;
    private boolean isPaused = false;

    private long lastSpawnTime;
    private long lastSpecialAttackTime = 0;
    private final long SPECIAL_ATTACK_COOLDOWN = 5000;

    // כפתורי סיום משחק
    private JButton restartBtn;
    private JButton menuBtn;

    public GamePanel(Main mainFrame) {
        this.mainFrame = mainFrame;
        this.setBounds(0, 0, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
        this.setLayout(null);
        this.setFocusable(true);

        player = new Car(Main.WINDOW_WIDTH / 2, Main.WINDOW_HEIGHT / 2);

        // יצירת כפתור Restart
        restartBtn = new JButton("RESTART");
        restartBtn.setBounds(Main.WINDOW_WIDTH / 2 - 160, Main.WINDOW_HEIGHT / 2 + 80, 150, 50);
        restartBtn.setVisible(false);
        restartBtn.addActionListener(e -> mainFrame.showGame());
        this.add(restartBtn);

        // יצירת כפתור Back to Menu
        menuBtn = new JButton("MENU");
        menuBtn.setBounds(Main.WINDOW_WIDTH / 2 + 10, Main.WINDOW_HEIGHT / 2 + 80, 150, 50);
        menuBtn.setVisible(false);
        menuBtn.addActionListener(e -> mainFrame.showMenu());
        this.add(menuBtn);

        for (int i = 0; i < 3; i++) spawnTarget();

        lastSecondTime = System.currentTimeMillis();
        lastSpawnTime = System.currentTimeMillis();

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_ESCAPE && !isGameOver) isPaused = !isPaused;
                if (isPaused || isGameOver) return;
                if (code == KeyEvent.VK_W) wPressed = true;
                if (code == KeyEvent.VK_S) sPressed = true;
                if (code == KeyEvent.VK_A) aPressed = true;
                if (code == KeyEvent.VK_D) dPressed = true;
                if (code == KeyEvent.VK_SPACE) performSpecialAttack();
            }

            @Override
            public void keyReleased(KeyEvent e) {
                int code = e.getKeyCode();
                if (code == KeyEvent.VK_W) wPressed = false;
                if (code == KeyEvent.VK_S) sPressed = false;
                if (code == KeyEvent.VK_A) aPressed = false;
                if (code == KeyEvent.VK_D) dPressed = false;
            }
        });

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!isGameOver && !isPaused) shoot(e.getPoint());
            }
        });

        gameThread = new Thread(this);
        gameThread.start();
    }

    private void shoot(Point mousePoint) {
        int centerX = player.getX() + player.getWidth() / 2;
        int centerY = player.getY() + player.getHeight() / 2;
        double shootAngle = (mousePoint != null) ? Math.atan2(mousePoint.y - centerY, mousePoint.x - centerX) : player.getAngle();
        bullets.add(new Bullet(centerX, centerY, shootAngle));
    }

    private void performSpecialAttack() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastSpecialAttackTime >= SPECIAL_ATTACK_COOLDOWN) {
            int centerX = player.getX() + player.getWidth() / 2, centerY = player.getY() + player.getHeight() / 2;
            for (int i = 0; i < 12; i++) bullets.add(new Bullet(centerX, centerY, (2 * Math.PI / 12) * i));
            lastSpecialAttackTime = currentTime;
        }
    }

    private void spawnTarget() {
        Random rand = new Random();
        int edge = rand.nextInt(4), startX = 0, startY = 0, sz = 40;
        if (edge == 0) { startX = rand.nextInt(Main.WINDOW_WIDTH - sz); startY = 10; }
        else if (edge == 1) { startX = rand.nextInt(Main.WINDOW_WIDTH - sz); startY = Main.WINDOW_HEIGHT - sz - 40; }
        else if (edge == 2) { startX = 10; startY = rand.nextInt(Main.WINDOW_HEIGHT - sz - 40); }
        else { startX = Main.WINDOW_WIDTH - sz - 20; startY = rand.nextInt(Main.WINDOW_HEIGHT - sz - 40); }
        targets.add(new Target(startX, startY, survivalScore));
    }

    private void update() {
        if (isGameOver || isPaused) return;

        long currentTime = System.currentTimeMillis();
        long tickRate = Math.max(400, 1000 - (survivalScore / 5) * 50);

        if (currentTime - lastSecondTime >= tickRate) {
            timeLeft--;
            survivalScore++;
            lastSecondTime = currentTime;

            // --- השורה החדשה שמפעילה את עדכון השיא ---
            mainFrame.updateBestScore(survivalScore);
        }

        if (currentTime - lastSpawnTime >= 1500) {
            spawnTarget(); lastSpawnTime = currentTime;
        }

        if (timeLeft <= 0) {
            isGameOver = true;
            restartBtn.setVisible(true);
            menuBtn.setVisible(true);
        }

        int dx = 0, dy = 0;
        if (wPressed) dy -= 1; if (sPressed) dy += 1; if (aPressed) dx -= 1; if (dPressed) dx += 1;
        player.move(dx, dy);

        Rectangle playerBounds = player.getBounds();
        for (Target t : targets) {
            t.move();
            if (playerBounds.intersects(t.getBounds())) {
                isGameOver = true;
                restartBtn.setVisible(true);
                menuBtn.setVisible(true);
            }
        }

        for (Bullet b : bullets) {
            b.move();
            Rectangle bBounds = b.getBounds();
            for (Target t : targets) {
                if (bBounds.intersects(t.getBounds())) {
                    t.hit();
                    if (t.getHealth() <= 0) { targets.remove(t); timeLeft += t.getTimeBonus(); }
                    bullets.remove(b); break;
                }
            }
            if (b.isOffScreen()) bullets.remove(b);
        }
    }

    @Override
    public void run() {
        while (isRunning) {
            update(); repaint();
            try { Thread.sleep(16); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Target t : targets) t.draw(g);
        for (Bullet b : bullets) b.draw(g);
        player.draw(g);

        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.setColor(Color.BLACK);
        g.drawString("Score: " + survivalScore, 20, 40);
        g.setColor(timeLeft <= 10 ? Color.RED : Color.BLUE);
        g.drawString("Time Left: " + timeLeft + "s", Main.WINDOW_WIDTH - 200, 40);

        g.setFont(new Font("Arial", Font.BOLD, 18));
        long timeSinceLastAttack = System.currentTimeMillis() - lastSpecialAttackTime;
        if (timeSinceLastAttack >= SPECIAL_ATTACK_COOLDOWN) {
            g.setColor(new Color(0, 150, 0));
            g.drawString("Special (SPACE): READY", 20, 70);
        } else {
            g.setColor(Color.GRAY);
            int remainingSeconds = (int)((SPECIAL_ATTACK_COOLDOWN - timeSinceLastAttack) / 1000) + 1;
            g.drawString("Special (SPACE): " + remainingSeconds + "s", 20, 70);
        }

        // --- השורות החדשות שמציירות את השיא האישי ---
        g.setColor(new Color(139, 69, 19)); // צבע חום/זהב לשיא
        g.drawString("Best Score: " + mainFrame.getBestScore(), 20, 100);

        if (isPaused && !isGameOver) {
            g.setColor(new Color(255, 255, 255, 100));
            g.fillRect(0, 0, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("PAUSED", Main.WINDOW_WIDTH / 2 - 100, Main.WINDOW_HEIGHT / 2);
        }

        if (isGameOver) {
            g.setColor(new Color(0, 0, 0, 150));
            g.fillRect(0, 0, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 60));
            g.drawString(timeLeft <= 0 ? "TIME'S UP!" : "CRASHED!", Main.WINDOW_WIDTH / 2 - 180, Main.WINDOW_HEIGHT / 2 - 50);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Final Score: " + survivalScore, Main.WINDOW_WIDTH / 2 - 100, Main.WINDOW_HEIGHT / 2 + 20);
        }
    }
}