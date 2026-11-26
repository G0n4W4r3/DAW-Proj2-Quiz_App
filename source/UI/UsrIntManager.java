package UI;

import classes.QuizEngine;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class UsrIntManager {

    public static final String WELCOME = "welcome";
    public static final String SETUP = "setup";
    public static final String QUIZ = "quiz";
    public static final String RESULT = "result";
    public static final String STATS = "stats";
    public static final String TEXT_WINDOW_TITLE = "Pet Quiz";

    private final JFrame frame;
    private final JPanel container;
    private final CardLayout cardLayout;
    private final Map<String, ScreenBase> screens;
    private final QuizEngine engine;

    public UsrIntManager(QuizEngine engine) {
        this.engine = engine;
        this.screens = new HashMap<>();
        this.cardLayout = new CardLayout();
        this.container = new JPanel(cardLayout);

        RegisterScreen(WELCOME, new ScreenWelcome(this));
        RegisterScreen(SETUP, new ScreenSetup(this));
        RegisterScreen(QUIZ, new ScreenQuiz(this));
        RegisterScreen(RESULT, new ScreenResults(this));
        RegisterScreen(STATS, new ScreenStats(this));

        frame = new JFrame(TEXT_WINDOW_TITLE);
        frame.setContentPane(container);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(720, 480));
        frame.setSize(820, 560);
        frame.setLocationRelativeTo(null);

        File iconFile = new File("source/assets/icon_quiz-nous_colls.png");
        if (iconFile.exists()) {
            ImageIcon icon = new ImageIcon(iconFile.getAbsolutePath());
            frame.setIconImage(icon.getImage());
        }

        frame.setVisible(true);

        Show(WELCOME);
    }

    private void RegisterScreen(String name, ScreenBase screen) {
        screens.put(name, screen);
        container.add(screen, name);
    }

    public void Show(String name) {
        ScreenBase screen = screens.get(name);
        screen.onShow();
        cardLayout.show(container, name);
    }

    public QuizEngine GetEngine() {
        return engine;
    }
}