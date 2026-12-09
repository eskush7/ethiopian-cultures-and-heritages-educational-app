package src;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ListScreen extends JPanel {

    private MainFrame mainFrame;
    private JLabel titleLabel;
    private JLabel emojiLabel;
    private JPanel itemsPanel;
    private JPanel quizSection;
    private JPanel quizCardArea;
    private JLabel quizFeedback;
    private JLabel quizProgress;
    private List<? extends CulturalItem> currentItems;
    private JScrollPane scrollPane;   // kept so we can scroll to quiz on reveal

    private ConfettiPanel confettiPanel;

    private List<CulturalItem.QuizQuestion> currentQuiz = new ArrayList<>();
    private int quizIdx       = 0;
    private int quizCorrect   = 0;
    private int correctStreak = 0;
    private String currentCategory = "";

    private static final Color BG = new Color(255, 245, 210);

    private static final Color[][] THEMES = {
        {new Color(44, 62, 80),   new Color(52, 73, 94)},
        {new Color(41, 128, 185), new Color(52, 152, 219)},
        {new Color(39, 174, 96),  new Color(46, 204, 113)}
    };
    private Color[] currentTheme = THEMES[0];

    private JPanel contentPanel;

    public ListScreen(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(null);
        setBackground(BG);

        contentPanel = buildContent();
        contentPanel.setBounds(0, 0, 900, 700);
        add(contentPanel);

        confettiPanel = new ConfettiPanel();
        confettiPanel.setBounds(0, 0, 900, 700);
        confettiPanel.setVisible(false);
        add(confettiPanel, 0);
    }

    @Override
    public void doLayout() {
        super.doLayout();
        if (contentPanel  != null) contentPanel.setBounds(0, 0, getWidth(), getHeight());
        if (confettiPanel != null) confettiPanel.setBounds(0, 0, getWidth(), getHeight());
    }

    private JPanel buildContent() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(BG);
        wrap.add(buildHeader(), BorderLayout.NORTH);

        JPanel scrollContent = new JPanel();
        scrollContent.setLayout(new BoxLayout(scrollContent, BoxLayout.Y_AXIS));
        scrollContent.setBackground(BG);

        // ── Items grid ───────────────────────────────────────────────────
        itemsPanel = new JPanel();
        itemsPanel.setLayout(new WrapLayout(FlowLayout.LEFT, 16, 16));
        itemsPanel.setBackground(BG);
        itemsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        itemsPanel.setAlignmentX(LEFT_ALIGNMENT);
        scrollContent.add(itemsPanel);

        // ── Section divider ──────────────────────────────────────────────
        JPanel divider = new JPanel();
        divider.setLayout(new BoxLayout(divider, BoxLayout.Y_AXIS));
        divider.setBackground(BG);
        divider.setBorder(new EmptyBorder(8, 18, 4, 18));
        divider.setAlignmentX(LEFT_ALIGNMENT);
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(210, 170, 110));
        divider.add(sep);
        scrollContent.add(divider);

        // ── "Take a Quiz" reveal button ──────────────────────────────────
        JPanel quizLaunchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 10));
        quizLaunchPanel.setBackground(BG);
        quizLaunchPanel.setAlignmentX(LEFT_ALIGNMENT);

        JButton quizLaunchBtn = new JButton("📝  Take a Quiz") {
            boolean hov = false;
            {
                setOpaque(false);
                setContentAreaFilled(false);
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { hov = true;  repaint(); }
                    public void mouseExited(MouseEvent e)  { hov = false; repaint(); }
                });
            }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = hov ? new Color(200, 120, 0) : new Color(160, 85, 0);
                g2.setPaint(new GradientPaint(0, 0, base, 0, getHeight(), base.darker()));
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 22, 22));
                g2.setColor(new Color(255, 210, 100, 120));
                g2.setStroke(new BasicStroke(1.8f));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth()-2, getHeight()-2, 22, 22));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        quizLaunchBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        quizLaunchBtn.setForeground(Color.WHITE);
        quizLaunchBtn.setBorderPainted(false);
        quizLaunchBtn.setFocusPainted(false);
        quizLaunchBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        quizLaunchBtn.setPreferredSize(new Dimension(200, 44));

        quizLaunchPanel.add(quizLaunchBtn);
        scrollContent.add(quizLaunchPanel);

        // ── Category quiz section (hidden until button click) ────────────
        quizSection = buildQuizSection();
        quizSection.setAlignmentX(LEFT_ALIGNMENT);
        quizSection.setVisible(false);
        scrollContent.add(quizSection);

        // FIX: add a bottom spacer so the last quiz option is never hidden
        // behind the bottom bar — gives 80 px breathing room beneath quiz.
        JPanel bottomSpacer = new JPanel();
        bottomSpacer.setBackground(BG);
        bottomSpacer.setPreferredSize(new Dimension(1, 80));
        bottomSpacer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        bottomSpacer.setAlignmentX(LEFT_ALIGNMENT);
        scrollContent.add(bottomSpacer);

        quizLaunchBtn.addActionListener(e -> {
            boolean nowVisible = !quizSection.isVisible();
            quizSection.setVisible(nowVisible);
            quizLaunchBtn.setText(nowVisible ? "✖  Close Quiz" : "📝  Take a Quiz");
            if (nowVisible) {
                resetQuiz();
                // Scroll so the quiz heading is visible after reveal
                SwingUtilities.invokeLater(() -> {
                    if (scrollPane != null) {
                        JScrollBar bar = scrollPane.getVerticalScrollBar();
                        // scroll to bottom so quiz is fully in view
                        bar.setValue(bar.getMaximum());
                    }
                });
            }
            scrollContent.revalidate();
            scrollContent.repaint();
        });

        scrollPane = new JScrollPane(scrollContent);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(BG);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        wrap.add(scrollPane, BorderLayout.CENTER);

        wrap.add(buildBottomBar(), BorderLayout.SOUTH);
        return wrap;
    }

    // ── loadCategory now reads from DatabaseHelper instead of DataStore ──
    public void loadCategory(String category) {
        currentCategory = category;
        switch (category) {
            case "Historical Places":
                currentItems = DatabaseHelper.getHistoricalPlaces();
                currentQuiz  = DatabaseHelper.getQuiz("historical_places");
                titleLabel.setText("Historical Places");
                emojiLabel.setText("🏛️");
                currentTheme = THEMES[0];
                break;
            case "Cultural Festivals":
                currentItems = DatabaseHelper.getCulturalFestivals();
                currentQuiz  = DatabaseHelper.getQuiz("festivals");
                titleLabel.setText("Cultural Festivals");
                emojiLabel.setText("🎊");
                currentTheme = THEMES[1];
                break;
            case "Instruments":
                currentItems = DatabaseHelper.getInstruments();
                currentQuiz  = DatabaseHelper.getQuiz("instruments");
                titleLabel.setText("Instruments");
                emojiLabel.setText("🎵");
                currentTheme = THEMES[2];
                break;
            default:
                currentItems = Collections.emptyList();
                currentQuiz  = new ArrayList<>();
        }
        rebuildCards();
        resetQuiz();
        // hide quiz panel when switching categories
        if (quizSection != null) quizSection.setVisible(false);
    }

    private void rebuildCards() {
        itemsPanel.removeAll();
        for (int i = 0; i < currentItems.size(); i++) {
            CulturalItem item = currentItems.get(i);
            Color cardColor = (i % 2 == 0) ? currentTheme[0] : currentTheme[1];
            JPanel card = buildCard(item, cardColor);
            final int idx = i;
            card.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    mainFrame.navigateToDetail(item, currentItems, idx);
                }
                @Override public void mouseEntered(MouseEvent e) {
                    card.setBackground(cardColor.brighter());
                    card.setCursor(new Cursor(Cursor.HAND_CURSOR));
                    card.repaint();
                }
                @Override public void mouseExited(MouseEvent e) {
                    card.setBackground(cardColor);
                    card.repaint();
                }
            });
            itemsPanel.add(card);
        }
        itemsPanel.revalidate();
        itemsPanel.repaint();
    }

    private JPanel buildCard(CulturalItem item, Color bg) {
        JPanel card = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 24, 24));
                g2.dispose();
            }
            @Override public boolean isOpaque() { return false; }
        };
        card.setBackground(bg);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(160, 115));
        card.setBorder(BorderFactory.createEmptyBorder(14, 12, 14, 12));

        JLabel emj = new JLabel(getItemEmoji(item), SwingConstants.CENTER);
        emj.setFont(new Font("Serif", Font.PLAIN, 28));
        emj.setAlignmentX(CENTER_ALIGNMENT);

        JLabel nameLbl = new JLabel(
            "<html><div style='width:130px; text-align:center;'>" + item.getName() + "</div></html>",
            SwingConstants.CENTER);
        nameLbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        nameLbl.setForeground(Color.WHITE);
        nameLbl.setAlignmentX(CENTER_ALIGNMENT);

        JLabel hint = new JLabel("Tap to learn! ›", SwingConstants.CENTER);
        hint.setFont(new Font("SansSerif", Font.ITALIC, 10));
        hint.setForeground(new Color(255, 255, 255, 180));
        hint.setAlignmentX(CENTER_ALIGNMENT);

        card.add(emj);
        card.add(Box.createVerticalStrut(6));
        card.add(nameLbl);
        card.add(Box.createVerticalGlue());
        card.add(hint);
        return card;
    }

    private String getItemEmoji(CulturalItem item) {
        if (item instanceof Instrument) return "🎵";
        if (item instanceof Tradition)  return "🎊";
        if (item instanceof Kingdom)    return "🏛️";
        return "🌟";
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(new Color(160, 85, 0));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        emojiLabel = new JLabel("🌟");
        emojiLabel.setFont(new Font("Serif", Font.PLAIN, 26));

        titleLabel = new JLabel("Category");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setForeground(new Color(255, 240, 175));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        left.setOpaque(false);
        left.add(emojiLabel);
        left.add(titleLabel);
        panel.add(left, BorderLayout.WEST);
        return panel;
    }

    private JPanel buildBottomBar() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        panel.setBackground(new Color(190, 110, 20));
        JButton back = makeBtn("🏠  Back to Home");
        back.addActionListener(e -> mainFrame.navigateToHome());
        panel.add(back);
        return panel;
    }

    private JButton makeBtn(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(new Color(130, 60, 0));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ═══════════════════════════════════════════════════════════════
    //  QUIZ SECTION
    // ═══════════════════════════════════════════════════════════════

    private JPanel buildQuizSection() {
        JPanel section = new JPanel();
        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setBackground(BG);
        section.setBorder(new EmptyBorder(14, 18, 24, 18));

        JLabel heading = new JLabel("🧠  Category Quiz");
        heading.setFont(new Font("SansSerif", Font.BOLD, 18));
        heading.setForeground(new Color(160, 85, 0));
        heading.setAlignmentX(LEFT_ALIGNMENT);
        section.add(heading);
        section.add(Box.createVerticalStrut(4));

        JLabel sub = new JLabel("Test what you've learned about everything in this category!");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(new Color(120, 90, 50));
        sub.setAlignmentX(LEFT_ALIGNMENT);
        section.add(sub);
        section.add(Box.createVerticalStrut(10));

        quizProgress = new JLabel(" ");
        quizProgress.setFont(new Font("SansSerif", Font.BOLD, 13));
        quizProgress.setForeground(new Color(90, 60, 20));
        quizProgress.setAlignmentX(LEFT_ALIGNMENT);
        section.add(quizProgress);
        section.add(Box.createVerticalStrut(8));

        // FIX: wrap quizCardArea in a plain JPanel with no max-height cap
        // so all 4 options are always visible without clipping.
        quizCardArea = new JPanel();
        quizCardArea.setLayout(new BoxLayout(quizCardArea, BoxLayout.Y_AXIS));
        quizCardArea.setBackground(BG);
        quizCardArea.setAlignmentX(LEFT_ALIGNMENT);
        section.add(quizCardArea);

        quizFeedback = new JLabel(" ", SwingConstants.LEFT);
        quizFeedback.setFont(new Font("SansSerif", Font.BOLD, 14));
        quizFeedback.setAlignmentX(LEFT_ALIGNMENT);
        section.add(Box.createVerticalStrut(8));
        section.add(quizFeedback);

        return section;
    }

    private void resetQuiz() {
        quizIdx       = 0;
        quizCorrect   = 0;
        correctStreak = 0;
        if (quizFeedback != null) quizFeedback.setText(" ");
        renderQuizCard();
    }

    private void renderQuizCard() {
        if (quizCardArea == null) return;
        quizCardArea.removeAll();
        quizFeedback.setText(" ");

        if (currentQuiz == null || currentQuiz.isEmpty()) {
            quizCardArea.add(note("No quiz available for this category yet."));
            quizProgress.setText(" ");
            quizCardArea.revalidate();
            quizCardArea.repaint();
            return;
        }

        if (quizIdx >= currentQuiz.size()) {
            quizProgress.setText("Quiz complete!");
            JLabel done = new JLabel("🎉  You scored " + quizCorrect + " out of "
                + currentQuiz.size() + "!  Great job exploring " + currentCategory + "!");
            done.setFont(new Font("SansSerif", Font.BOLD, 15));
            done.setForeground(new Color(25, 140, 25));
            done.setAlignmentX(LEFT_ALIGNMENT);
            quizCardArea.add(done);
            quizCardArea.add(Box.createVerticalStrut(10));
            JButton retry = makeCyanBtn("🔁  Retry Quiz");
            retry.setAlignmentX(LEFT_ALIGNMENT);
            retry.addActionListener(e -> resetQuiz());
            quizCardArea.add(retry);
            quizCardArea.revalidate();
            quizCardArea.repaint();
            return;
        }

        quizProgress.setText("Question " + (quizIdx + 1) + " of " + currentQuiz.size());

        CulturalItem.QuizQuestion q = currentQuiz.get(quizIdx);

        JLabel qLbl = new JLabel(
            "<html><div style='width:600px;'><b>Q" + (quizIdx + 1) + ":</b>  " + q.question + "</div></html>");
        qLbl.setFont(new Font("SansSerif", Font.BOLD, 14));
        qLbl.setForeground(new Color(60, 25, 0));
        qLbl.setBorder(new EmptyBorder(0, 0, 10, 0));
        qLbl.setAlignmentX(LEFT_ALIGNMENT);
        quizCardArea.add(qLbl);

        List<String> opts = new ArrayList<>(Arrays.asList(q.options));
        Collections.shuffle(opts);

        for (String opt : opts) {
            JButton btn = makeOptionBtn(opt, opt.equals(q.correctAnswer), q.correctAnswer);
            quizCardArea.add(btn);
            quizCardArea.add(Box.createVerticalStrut(6));
        }

        // FIX: after rebuilding options force the scroll pane to recalculate
        // its preferred size so the 4th option isn't clipped by the viewport.
        SwingUtilities.invokeLater(() -> {
            quizCardArea.revalidate();
            quizCardArea.repaint();
            if (scrollPane != null) {
                scrollPane.revalidate();
                scrollPane.repaint();
            }
        });
    }

    private JButton makeOptionBtn(String text, boolean isCorrect, String correctAnswer) {
        JButton btn = new JButton("<html><div style='width:560px;'>" + text + "</div></html>") {
            boolean hov = false;
            {
                setOpaque(false);
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { if (isEnabled()) { hov = true;  repaint(); } }
                    public void mouseExited(MouseEvent e)  { if (isEnabled()) { hov = false; repaint(); } }
                });
            }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = isEnabled()
                    ? (hov ? new Color(0, 170, 190) : new Color(0, 120, 140))
                    : getBackground();
                g2.setPaint(new GradientPaint(0, 0, base, 0, getHeight(), base.darker()));
                g2.fill(new RoundRectangle2D.Float(1, 1, getWidth()-2, getHeight()-2, 18, 18));
                g2.setColor(new Color(0, 95, 110));
                g2.setStroke(new BasicStroke(1.8f));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth()-2, getHeight()-2, 18, 18));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        btn.setForeground(Color.WHITE);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, btn.getPreferredSize().height + 10));
        btn.setAlignmentX(LEFT_ALIGNMENT);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> handleAnswer(btn, isCorrect, correctAnswer));
        return btn;
    }

    private void handleAnswer(JButton clicked, boolean isCorrect, String correctAnswer) {
        for (Component c : quizCardArea.getComponents())
            if (c instanceof JButton) c.setEnabled(false);

        if (isCorrect) {
            quizCorrect++;
            correctStreak++;
            clicked.setBackground(new Color(80, 210, 80));
            clicked.setForeground(Color.WHITE);
            clicked.setOpaque(true);
            quizFeedback.setForeground(new Color(20, 150, 20));
            quizFeedback.setText("⭐  Correct!  Well done!  ⭐");
            confettiPanel.celebrate(Math.min(correctStreak, 3));
            Timer t = new Timer(1600, ev -> { quizIdx++; renderQuizCard(); });
            t.setRepeats(false); t.start();
        } else {
            correctStreak = 0;
            clicked.setBackground(new Color(235, 70, 70));
            clicked.setForeground(Color.WHITE);
            clicked.setOpaque(true);
            for (Component c : quizCardArea.getComponents()) {
                if (c instanceof JButton) {
                    JButton b = (JButton) c;
                    String bt = b.getText().replaceAll("<[^>]*>", "").trim();
                    if (bt.equals(correctAnswer)) {
                        b.setBackground(new Color(80, 210, 80));
                        b.setForeground(Color.WHITE);
                        b.setOpaque(true);
                    }
                }
            }
            quizFeedback.setForeground(new Color(180, 20, 20));
            quizFeedback.setText("❌  Not quite!  The correct answer is:  ✅  " + correctAnswer);
            Timer t = new Timer(2400, ev -> { quizIdx++; renderQuizCard(); });
            t.setRepeats(false); t.start();
        }
    }

    private JButton makeCyanBtn(String text) {
        JButton b = new JButton(text) {
            boolean hov = false;
            {
                setOpaque(true);
                addMouseListener(new MouseAdapter() {
                    public void mouseEntered(MouseEvent e) { hov = true;  repaint(); }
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
        b.setMaximumSize(new Dimension(150, 34));
        return b;
    }

    private JLabel note(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(new Color(150, 120, 80));
        l.setAlignmentX(LEFT_ALIGNMENT);
        return l;
    }

    static class WrapLayout extends FlowLayout {
        WrapLayout(int align, int hgap, int vgap) { super(align, hgap, vgap); }
        @Override public Dimension preferredLayoutSize(Container target) { return layoutSize(target, true); }
        @Override public Dimension minimumLayoutSize(Container target)   { return layoutSize(target, false); }
        private Dimension layoutSize(Container target, boolean preferred) {
            synchronized (target.getTreeLock()) {
                int targetWidth = target.getWidth();
                if (targetWidth == 0) return new Dimension(1, 1);
                Insets ins = target.getInsets();
                int maxw  = targetWidth - ins.left - ins.right - getHgap() * 2;
                int totalH = ins.top + ins.bottom + getVgap();
                int rowW = 0, rowH = 0;
                for (Component c : target.getComponents()) {
                    if (!c.isVisible()) continue;
                    Dimension d = preferred ? c.getPreferredSize() : c.getMinimumSize();
                    if (rowW + d.width > maxw && rowW > 0) {
                        totalH += rowH + getVgap();
                        rowW = 0; rowH = 0;
                    }
                    rowW += d.width + getHgap();
                    rowH = Math.max(rowH, d.height);
                }
                totalH += rowH;
                return new Dimension(maxw, totalH);
            }
        }
    }
}