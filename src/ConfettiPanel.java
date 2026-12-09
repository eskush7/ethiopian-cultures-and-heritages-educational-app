package src;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * ConfettiPanel — draws animated confetti + floating stars as a celebration overlay.
 * Uses a transparent JPanel painted over the parent frame.
 * Pure Java AWT/Swing, no external libraries.
 */
public class ConfettiPanel extends JPanel {

    private static final int PARTICLE_COUNT = 80;
    private static final Random RND = new Random();

    private List<Particle> particles = new ArrayList<>();
    private Timer animTimer;
    private int tick = 0;
    private static final int DURATION_TICKS = 120; // ~4 seconds at 30fps

    // Stars displayed in the center
    private String starText = "";
    private float starAlpha = 1.0f;

    public ConfettiPanel() {
        setOpaque(false);
        setLayout(null);
    }

    /** Start the confetti animation with a star count */
    public void celebrate(int stars) {
        particles.clear();
        tick = 0;
        starAlpha = 1.0f;

        // Build star text (up to 3 stars)
        StringBuilder sb = new StringBuilder();
        int starCount = Math.min(stars, 3);
        for (int i = 0; i < starCount; i++) sb.append("⭐");
        starText = sb.toString();

        // Create particles
        int w = getWidth() > 0 ? getWidth() : 700;
        for (int i = 0; i < PARTICLE_COUNT; i++) {
            particles.add(new Particle(w));
        }

        // Start animation timer at ~30fps
        if (animTimer != null && animTimer.isRunning()) animTimer.stop();
        animTimer = new Timer(33, e -> {
            tick++;
            for (Particle p : particles) p.update();
            starAlpha = Math.max(0f, 1f - (tick / (float) DURATION_TICKS));
            repaint();
            if (tick >= DURATION_TICKS) {
                ((Timer) e.getSource()).stop();
                setVisible(false);
            }
        });
        setVisible(true);
        animTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw particles
        for (Particle p : particles) {
            g2.setColor(p.color);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, p.alpha));
            g2.rotate(p.rotation, p.x + p.size / 2.0, p.y + p.size / 2.0);
            if (p.isCircle) {
                g2.fillOval((int) p.x, (int) p.y, p.size, p.size);
            } else {
                g2.fillRect((int) p.x, (int) p.y, p.size, p.size / 2);
            }
            g2.rotate(-p.rotation, p.x + p.size / 2.0, p.y + p.size / 2.0);
        }

        // Draw star text in center with fade
        if (!starText.isEmpty() && starAlpha > 0) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, starAlpha));
            Font starFont = new Font("Serif", Font.BOLD, 52);
            g2.setFont(starFont);
            FontMetrics fm = g2.getFontMetrics();
            int sw = fm.stringWidth(starText);
            int cx = (getWidth() - sw) / 2;
            int cy = getHeight() / 2;

            // Shadow
            g2.setColor(new Color(0, 0, 0, 100));
            g2.drawString(starText, cx + 3, cy + 3);
            // Main text
            g2.setColor(new Color(255, 220, 0));
            g2.drawString(starText, cx, cy);

            // "Correct!" label
            g2.setFont(new Font("SansSerif", Font.BOLD, 26));
            String label = "Correct! Amazing! 🎉";
            int lw = g2.getFontMetrics().stringWidth(label);
            g2.setColor(new Color(50, 200, 50));
            g2.drawString(label, (getWidth() - lw) / 2, cy + 50);
        }

        g2.dispose();
    }

    // ── Particle inner class ─────────────────────────────────────────────────
    private static class Particle {
        float x, y, vx, vy;
        float alpha = 1.0f;
        float rotation, rotationSpeed;
        int size;
        boolean isCircle;
        Color color;

        static final Color[] COLORS = {
            new Color(255, 80, 80),  new Color(80, 200, 80),
            new Color(80, 140, 255), new Color(255, 220, 0),
            new Color(255, 140, 0),  new Color(200, 80, 255),
            new Color(255, 255, 255)
        };

        Particle(int panelWidth) {
            x  = RND.nextFloat() * panelWidth;
            y  = -RND.nextInt(100) - 10f;
            vx = (RND.nextFloat() - 0.5f) * 3f;
            vy = 2f + RND.nextFloat() * 4f;
            size = 8 + RND.nextInt(12);
            isCircle = RND.nextBoolean();
            rotation = RND.nextFloat() * (float) Math.PI * 2;
            rotationSpeed = (RND.nextFloat() - 0.5f) * 0.2f;
            color = COLORS[RND.nextInt(COLORS.length)];
        }

        void update() {
            x += vx;
            y += vy;
            vy += 0.05f; // gravity
            rotation += rotationSpeed;
            alpha = Math.max(0f, alpha - 0.008f);
        }
    }
}
