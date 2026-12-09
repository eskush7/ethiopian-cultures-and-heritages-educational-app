package src;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private static final String HOME   = "HOME";
    private static final String LIST   = "LIST";
    private static final String DETAIL = "DETAIL";

    private CardLayout   cards;
    private JPanel       mainPanel;
    private HomeScreen   homeScreen;
    private ListScreen   listScreen;
    private DetailScreen detailScreen;

    public MainFrame() {
        setTitle("Ethiopian Cultural Heritage");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 235, 210));
        setMinimumSize(new Dimension(620, 500));

        DatabaseHelper.init();


        cards     = new CardLayout();
        mainPanel = new JPanel(cards);

        homeScreen   = new HomeScreen(this);
        listScreen   = new ListScreen(this);
        detailScreen = new DetailScreen(this);

        mainPanel.add(homeScreen,   HOME);
        mainPanel.add(listScreen,   LIST);
        mainPanel.add(detailScreen, DETAIL);

        add(mainPanel);
        cards.show(mainPanel, HOME);
        setVisible(true);
    }

    public void navigateToHome() {
        cards.show(mainPanel, HOME);
    }

    public void navigateToList(String category) {
        listScreen.loadCategory(category);
        cards.show(mainPanel, LIST);
    }

    public void navigateToDetail(CulturalItem item, List<? extends CulturalItem> list, int index) {
        detailScreen.loadItem(item, list, index);
        cards.show(mainPanel, DETAIL);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(MainFrame::new);
    }
}
