package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

/**
 * HomeScreen — Children-friendly home showing 3 flat categories:
 *   Historical Places | Cultural Festivals | Instruments
 */
public class HomeScreen extends JPanel {

    private MainFrame mainFrame;

    public HomeScreen(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setOpaque(false);
        add(buildTitlePanel(), BorderLayout.NORTH);
        add(buildCategoryGrid(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(
            0, 0, new Color(255, 245, 210),
            0, getHeight(), new Color(255, 210, 100));
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }

    // ── Title panel ──────────────────────────────────────────────────────────
    private JPanel buildTitlePanel() {
        JPanel panel = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(new Color(160, 85, 0));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 16, 20));

//        JLabel flag = centeredLabel("🇪🇹", 46, Font.PLAIN, Color.WHITE);
        JLabel title = centeredLabel("Ethiopian Cultural Heritage", 26, Font.BOLD, new Color(255, 250, 200));
        JLabel sub   = centeredLabel("Explore · Learn · Discover! 🌟", 14, Font.ITALIC, new Color(255, 215, 140));


    /* 
        panel.add(flag);
        panel.add(Box.createVerticalStrut(4));*/
        panel.add(title);
        panel.add(Box.createVerticalStrut(3));
        panel.add(sub);
        return panel;
    }

    // ── 3-category grid (2 on top, 1 centered below — all equal size) ──
    private JPanel buildCategoryGrid() {
        JPanel outer = new JPanel(new GridLayout(2, 1, 0, 30));
        outer.setOpaque(false);
        outer.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // ── Top row: two equal buttons ──
        JPanel topRow = new JPanel(new GridLayout(1, 2, 30, 0));
        topRow.setOpaque(false);

        JButton hist = makeCategoryBtn(
            "🏛️", "Historical Places", "Axum, Lalibela, Konso & more",
            new Color(150, 60, 10), new Color(200, 95, 25));
        JButton fest = makeCategoryBtn(
            "🎊", "Cultural Festivals", "Timket, Meskel, Fichee & more",
            new Color(160, 20, 100), new Color(210, 45, 135));

        hist.addActionListener(e -> mainFrame.navigateToList("Historical Places"));
        fest.addActionListener(e -> mainFrame.navigateToList("Cultural Festivals"));
        topRow.add(hist);
        topRow.add(fest);

        // ── Bottom row: 3 equal columns, button in the middle ──
        JButton inst = makeCategoryBtn(
            "🎵", "Instruments", "Krar, Begena, Kebero & more",
            new Color(30, 100, 160), new Color(50, 140, 210));
        inst.addActionListener(e -> mainFrame.navigateToList("Instruments"));

        JPanel bottomRow = new JPanel(new GridLayout(1, 3, 30, 0));
        bottomRow.setOpaque(false);
        JPanel left  = new JPanel(); left.setOpaque(false);
        JPanel right = new JPanel(); right.setOpaque(false);
        bottomRow.add(left);
        bottomRow.add(inst);
        bottomRow.add(right);

        outer.add(topRow);
        outer.add(bottomRow);
        return outer;
    }
    // ── Footer ───────────────────────────────────────────────────────────────
    private JPanel buildFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(new Color(160, 85, 0));
        JLabel lbl = centeredLabel(
            "Learn about Ethiopia's amazing heritage! 🌍", 11, Font.PLAIN, new Color(255, 225, 160));
        panel.add(lbl);
        return panel;
    }

    // ── Big category button ──────────────────────────────────────────────────
    private JButton makeCategoryBtn(String emoji, String title, String subtitle,
                                    Color bgNorm, Color bgHover) {
                                        
        JButton btn = new JButton() {
            private boolean hovered = false;
            {
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                    public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
                });
            }
           
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Background
                Color bg = hovered ? bgHover : bgNorm;
                g2.setColor(bg);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight() - 5, 28, 28));
                // Bottom shadow strip
                g2.setColor(bgNorm.darker());
                g2.fill(new RoundRectangle2D.Float(0, getHeight() - 9, getWidth(), 9, 28, 28));

              // Emoji
g2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 70));
FontMetrics fm = g2.getFontMetrics();
int ex = (getWidth() - fm.stringWidth(emoji)) / 2;
g2.setColor(Color.WHITE);
g2.drawString(emoji, ex, 80);

               // Title
g2.setFont(new Font("SansSerif", Font.BOLD, 18));
fm = g2.getFontMetrics();
int tx = (getWidth() - fm.stringWidth(title)) / 2;
g2.drawString(title, tx, 120);

                // Subtitle (word-wrap)
                g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
                fm = g2.getFontMetrics();
                g2.setColor(new Color(255, 255, 255, 195));
                String[] words = subtitle.split(" ");
                StringBuilder line = new StringBuilder();
                int sy = 150;
                for (String w : words) {
                    String test = line.length() == 0 ? w : line + " " + w;
                    if (fm.stringWidth(test) > getWidth() - 16) {
                        int lx = (getWidth() - fm.stringWidth(line.toString())) / 2;
                        g2.drawString(line.toString(), lx, sy);
                        sy += 14;
                        line = new StringBuilder(w);
                    } else {
                        line = new StringBuilder(test);
                    }
                }
                if (line.length() > 0) {
                    int lx = (getWidth() - fm.stringWidth(line.toString())) / 2;
                    g2.drawString(line.toString(), lx, sy);
                }

                g2.dispose();
            }
        };
         btn.setPreferredSize(new Dimension(400, 300));
        btn.setMinimumSize(new Dimension(400, 300));
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
      
       return btn;
    }

    private JLabel centeredLabel(String text, int size, int style, Color color) {
        JLabel lbl = new JLabel(text, SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", style, size));
        lbl.setForeground(color);
        lbl.setAlignmentX(CENTER_ALIGNMENT);
        return lbl;
    }
}
