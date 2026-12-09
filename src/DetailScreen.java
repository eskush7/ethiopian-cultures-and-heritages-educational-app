package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import javax.imageio.ImageIO;
import java.util.List;

/**
 * DetailScreen — shows one item with:
 *   - Image (or, for Ge'ez numbers, the symbol itself) centered at top
 *   - Q&A reveal cards (tap question → answer appears), text wraps naturally
 *
 * Quizzes are no longer shown per item here. Each category instead has one
 * combined quiz at the end of its list screen (see ListScreen), covering
 * everything in that category in one place.
 */
public class DetailScreen extends JPanel {

    private MainFrame mainFrame;
    private List<? extends CulturalItem> currentList;
    private int currentIndex;

    // UI components
    private JLabel  nameLabel;
    private JLabel  badgeLabel;
    private JLabel  imageLabel;
    private JLabel  descLabel;
    private JPanel  qaPanel;
    private JPanel  navBar;

    private static final Color BG      = new Color(255, 245, 210);
    private static final Color HDR_BG  = new Color(160, 85, 0);
    private static final Color QA_Q    = new Color(255, 205, 85);
    private static final Color QA_A    = new Color(210, 245, 200);

    // Fixed content width used to size wrapped HTML text inside Q&A cards
    // and the image area, so long sentences wrap onto new lines instead of
    // growing the card (and forcing the scroll pane to add a horizontal
    // scrollbar).
    private static final int CONTENT_WRAP_WIDTH = 660;

    public DetailScreen(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(BG);
        add(buildContent(), BorderLayout.CENTER);
    }

    // ── Build main content ───────────────────────────────────────────────────
    private JPanel buildContent() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(BG);
        wrap.add(buildTopBar(), BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(BG);
        center.setBorder(new EmptyBorder(14, 22, 20, 22));

        // Image
        imageLabel = new JLabel("", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(270, 200));
        imageLabel.setMinimumSize(new Dimension(270, 200));
        imageLabel.setMaximumSize(new Dimension(270, 200));
        imageLabel.setOpaque(true);
        imageLabel.setBackground(new Color(240, 220, 180));
        imageLabel.setFont(new Font("Serif", Font.PLAIN, 56));
        imageLabel.setBorder(BorderFactory.createLineBorder(new Color(200, 140, 50), 3));
        imageLabel.setAlignmentX(CENTER_ALIGNMENT);

        JPanel imgWrap = new JPanel(new FlowLayout(FlowLayout.CENTER));
        imgWrap.setBackground(BG);
        imgWrap.add(imageLabel);
        center.add(imgWrap);
        center.add(Box.createVerticalStrut(8));

        // Badge
        badgeLabel = new JLabel(" ", SwingConstants.CENTER);
        badgeLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        badgeLabel.setForeground(new Color(130, 55, 0));
        badgeLabel.setAlignmentX(CENTER_ALIGNMENT);
        center.add(badgeLabel);
        center.add(Box.createVerticalStrut(14));

        // Description paragraph — wraps naturally within the content width
        // instead of being clipped or scrolling horizontally.
        center.add(sectionTitle("📖  About"));
        center.add(Box.createVerticalStrut(6));
        descLabel = new JLabel();
        descLabel.setAlignmentX(LEFT_ALIGNMENT);
        descLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descLabel.setForeground(new Color(70, 50, 20));
        center.add(descLabel);
        center.add(Box.createVerticalStrut(18));

        // Q&A section
        center.add(sectionTitle("🤔  Tap a question to discover the answer!"));
        center.add(Box.createVerticalStrut(7));
        qaPanel = new JPanel();
        qaPanel.setLayout(new BoxLayout(qaPanel, BoxLayout.Y_AXIS));
        qaPanel.setBackground(BG);
        qaPanel.setAlignmentX(LEFT_ALIGNMENT);
        center.add(qaPanel);

        JScrollPane scroll = new JScrollPane(center);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getViewport().setBackground(BG);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        wrap.add(scroll, BorderLayout.CENTER);

        navBar = buildNavBar();
        wrap.add(navBar, BorderLayout.SOUTH);
        return wrap;
    }

    // ── Load an item ─────────────────────────────────────────────────────────
    public void loadItem(CulturalItem item, List<? extends CulturalItem> list, int index) {
        this.currentList  = list;
        this.currentIndex = index;

        nameLabel.setText(item.getName());

        // Badge
        if (item instanceof Instrument)
            badgeLabel.setText("🪵  Made of: " + ((Instrument) item).getMaterial());
        else if (item instanceof Kingdom)
            badgeLabel.setText("📅  Period: " + ((Kingdom) item).getPeriod());
        else if (item instanceof Tradition) {
            Tradition t = (Tradition) item;
            badgeLabel.setText("📍 " + t.getRegion() + "   •   " + t.getStatus());
        }

        loadImage(item.getImagePath());

        setDescription(item.getDescription());
        buildQACards(item);
        updateNavButtons();

        revalidate();
        repaint();
    }

    // Sets the description as a properly wrapped paragraph: HTML with a
    // fixed pixel width so long statements flow onto multiple lines and
    // read naturally, instead of growing the label's preferred width and
    // forcing the surrounding scroll pane into horizontal scrolling.
    private void setDescription(String text) {
        descLabel.setText("<html><div style='width:" + CONTENT_WRAP_WIDTH + "px;'>" + text + "</div></html>");
    }

    // ── Image ────────────────────────────────────────────────────────────────
    // Loads item images reliably no matter how/where the app is launched from.
    // Uses ImageIO (synchronous, no async race condition) and resolves the
    // path as a classpath resource first, falling back to a couple of
    // sensible filesystem locations for convenience during development.
    private void loadImage(String path) {
        imageLabel.setFont(new Font("Serif", Font.PLAIN, 56));
        BufferedImage img = readImage(path);
        if (img != null) {
            Image scaled = img.getScaledInstance(270, 200, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaled));
            imageLabel.setText("");
        } else {
            imageLabel.setIcon(null);
            imageLabel.setText("🖼️");
        }
    }

    private BufferedImage readImage(String path) {
        if (path == null || path.isEmpty()) return null;

        String fileName = path.replace('\\', '/');
        int slash = fileName.lastIndexOf('/');
        if (slash >= 0) fileName = fileName.substring(slash + 1);

        String[] classpathCandidates = {
            "/images/" + fileName,
            "/" + fileName,
            "images/" + fileName
        };
        for (String candidate : classpathCandidates) {
            try (InputStream in = DetailScreen.class.getResourceAsStream(candidate)) {
                if (in != null) {
                    BufferedImage img = ImageIO.read(in);
                    if (img != null) return img;
                }
            } catch (IOException ignored) {
                // try next candidate
            }
        }

        URL url = DetailScreen.class.getClassLoader().getResource("images/" + fileName);
        if (url == null) url = DetailScreen.class.getClassLoader().getResource(fileName);
        if (url != null) {
            try {
                BufferedImage img = ImageIO.read(url);
                if (img != null) return img;
            } catch (IOException ignored) {
                // fall through to filesystem fallback
            }
        }

        String[] fsCandidates = {
            path,
            "images/" + fileName,
            "../images/" + fileName,
            "src/images/" + fileName
        };
        for (String candidate : fsCandidates) {
            File f = new File(candidate);
            if (f.exists() && f.isFile()) {
                try {
                    BufferedImage img = ImageIO.read(f);
                    if (img != null) return img;
                } catch (IOException ignored) {
                    // try next candidate
                }
            }
        }

        return null;
    }

    // ── Q&A cards ────────────────────────────────────────────────────────────
    private void buildQACards(CulturalItem item) {
        qaPanel.removeAll();
        for (String[] pair : item.getQaPairs()) {
            qaPanel.add(makeQACard(pair[0], pair[1]));
            qaPanel.add(Box.createVerticalStrut(8));
        }
        qaPanel.revalidate();
        qaPanel.repaint();
    }

    private JPanel makeQACard(String question, String answer) {
        JPanel card = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, QA_Q.brighter(), 0, getHeight(), QA_Q.darker());
                g2.setPaint(gp);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 22, 22));
                g2.setColor(new Color(255, 255, 255, 120));
                g2.setStroke(new BasicStroke(1.5f));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 22, 22));
                g2.dispose();
            }
            @Override public boolean isOpaque() { return false; }
        };
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(QA_Q);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(10, 14, 10, 14),
            BorderFactory.createEmptyBorder(0, 0, 0, 0)));
        // No fixed maximum height: a card with a long, wrapped answer is now
        // allowed to grow taller instead of clipping or scrolling sideways.
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        card.setAlignmentX(LEFT_ALIGNMENT);

        JPanel qRow = new JPanel(new BorderLayout(8, 0));
        qRow.setOpaque(false);
        JLabel qIco = new JLabel("❓");
        qIco.setFont(new Font("Serif", Font.PLAIN, 18));
        // Question text wraps within the content width instead of growing
        // sideways — this is the fix for the horizontal-scrolling bug.
        JLabel qLbl = new JLabel("<html><div style='width:" + (CONTENT_WRAP_WIDTH - 70) + "px;'><b>" + question + "</b></div></html>");
        qLbl.setFont(new Font("SansSerif", Font.BOLD, 14));
        qLbl.setForeground(new Color(70, 40, 0));
        JLabel hint = new JLabel("tap ▾");
        hint.setFont(new Font("SansSerif", Font.ITALIC, 12));
        hint.setForeground(new Color(90, 55, 10));
        qRow.add(qIco, BorderLayout.WEST);
        qRow.add(qLbl, BorderLayout.CENTER);
        qRow.add(hint, BorderLayout.EAST);
        card.add(qRow);

        JPanel ansPanel = new JPanel(new BorderLayout(8, 0));
        ansPanel.setBackground(QA_A);
        ansPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(2, 0, 0, 0, new Color(110, 195, 95)),
            new EmptyBorder(10, 10, 10, 10)));
        JLabel aIco = new JLabel("💡");
        aIco.setFont(new Font("Serif", Font.PLAIN, 18));
        // Answer text also wraps as a proper paragraph within the content
        // width, instead of extending the card off-screen.
        JLabel aLbl = new JLabel("<html><div style='width:" + (CONTENT_WRAP_WIDTH - 70) + "px;'>" + answer + "</div></html>");
        aLbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        aLbl.setForeground(new Color(30, 95, 35));
        ansPanel.add(aIco, BorderLayout.WEST);
        ansPanel.add(aLbl, BorderLayout.CENTER);
        ansPanel.setVisible(false);
        card.add(Box.createVerticalStrut(8));
        card.add(ansPanel);

        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new MouseAdapter() {
            boolean open = false;
            public void mouseClicked(MouseEvent e) {
                open = !open;
                ansPanel.setVisible(open);
                hint.setText(open ? "tap ▴" : "tap ▾");
                card.repaint();
                qaPanel.revalidate(); qaPanel.repaint();
            }
            public void mouseEntered(MouseEvent e) { if (!open) card.setBackground(QA_Q.brighter()); }
            public void mouseExited(MouseEvent e)  { if (!open) card.setBackground(QA_Q); }
        });
        return card;
    }

    // ── Top bar ──────────────────────────────────────────────────────────────
    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                GradientPaint gp = new GradientPaint(0, 0, new Color(165, 80, 20), 0, getHeight(), new Color(200, 115, 35));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(255, 255, 255, 35));
                g2.fillOval(getWidth() - 120, 10, 110, 110);
                g2.dispose();
            }
        };
        bar.setOpaque(false);
        bar.setBorder(new EmptyBorder(16, 20, 16, 20));
        nameLabel = new JLabel("Item");
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 26));
        nameLabel.setForeground(new Color(255, 245, 200));

        JLabel subtitle = new JLabel("Scroll down for facts. The quiz for this category is at the end of its list.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(255, 235, 190));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(nameLabel);
        left.add(Box.createVerticalStrut(4));
        left.add(subtitle);
        bar.add(left, BorderLayout.WEST);
        return bar;
    }

    // ── Nav bar ──────────────────────────────────────────────────────────────
    private JPanel buildNavBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 8));
        bar.setBackground(new Color(190, 110, 20));

        JButton prev = makeCyanBtn("◀  Previous"); prev.setName("PREV");
        JButton back = makeCyanBtn("🏠  Back to List");
        JButton next = makeCyanBtn("Next  ▶");     next.setName("NEXT");

        prev.setPreferredSize(new Dimension(155, 38));
        back.setPreferredSize(new Dimension(155, 38));
        next.setPreferredSize(new Dimension(155, 38));

        prev.addActionListener(e -> { if (currentIndex > 0) { currentIndex--; loadItem(currentList.get(currentIndex), currentList, currentIndex); } });
        back.addActionListener(e -> navigateBackToList());
        next.addActionListener(e -> { if (currentIndex < currentList.size()-1) { currentIndex++; loadItem(currentList.get(currentIndex), currentList, currentIndex); } });

        bar.add(prev); bar.add(back); bar.add(next);
        return bar;
    }

    private void updateNavButtons() {
        if (navBar == null) return;
        for (Component c : navBar.getComponents()) {
            if (!(c instanceof JButton)) continue;
            JButton b = (JButton) c;
            if ("PREV".equals(b.getName())) b.setEnabled(currentIndex > 0);
            if ("NEXT".equals(b.getName())) b.setEnabled(currentIndex < currentList.size()-1);
        }
    }

    private void navigateBackToList() {
        if (currentList == null || currentList.isEmpty()) { mainFrame.navigateToHome(); return; }
        CulturalItem first = currentList.get(0);
        if      (first instanceof Instrument) mainFrame.navigateToList("Instruments");
        else if (first instanceof Kingdom)    mainFrame.navigateToList("Historical Places");
        else if (first instanceof Tradition)  mainFrame.navigateToList("Cultural Festivals");
        else mainFrame.navigateToHome();
    }

    private JButton makeCyanBtn(String text) {
        JButton b = new JButton(text) {
            boolean hov = false;
            {
                setOpaque(true);
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { hov = true; repaint(); }
                    public void mouseExited(MouseEvent e)  { hov = false; repaint(); }
                });
            }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = hov ? new Color(0, 180, 205) : new Color(0, 125, 145);
                g2.setPaint(new GradientPaint(0, 0, base, 0, getHeight(), base.darker()));
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
                g2.setColor(base.brighter());
                g2.setStroke(new BasicStroke(1.3f));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 16, 16));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        b.setOpaque(true);
        b.setBackground(new Color(0, 125, 145));
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(150, 34));
        return b;
    }

    private JLabel sectionTitle(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 14));
        l.setForeground(HDR_BG);
        l.setAlignmentX(LEFT_ALIGNMENT);
        return l;
    }
}
