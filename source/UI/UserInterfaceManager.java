package UI;

import classes.QuizEngine;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.util.HashMap;
import java.util.Map;

public class UserInterfaceManager {
    public static final String WELCOME = "welcome";
    public static final String SETUP   = "setup";
    public static final String QUIZ    = "quiz";
    public static final String RESULT  = "result";
    public static final String STATS   = "stats";

    private final JFrame frame;
    private final JPanel container;
    private final CardLayout cardLayout;
    private final Map<String, BaseInterface> screens;
    private final QuizEngine engine;

    public UserInterfaceManager(QuizEngine engine) {
        this.engine = engine;
        this.screens = new HashMap<>();
        this.cardLayout = new CardLayout();
        this.container = new JPanel(cardLayout);

        RegisterScreen(WELCOME, new WelcomeScreen(this));
        RegisterScreen(SETUP,   new SetupScreen(this));
        RegisterScreen(QUIZ,    new QuizScreen(this));
        RegisterScreen(RESULT,  new ResultScreen(this));
        RegisterScreen(STATS,   new StatsScreen(this));

        frame = new JFrame("Pet Quiz");
        frame.setContentPane(container);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(720, 480));
        frame.setSize(820, 560);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        Show(WELCOME);
    }

    private void RegisterScreen(String name, BaseInterface screen) {
        screens.put(name, screen);
        container.add(screen, name);
    }

    public void Show(String name) {
        BaseInterface screen = screens.get(name);
        screen.onShow();
        cardLayout.show(container, name);
    }

    public QuizEngine GetEngine() {
        return engine;
    }
}