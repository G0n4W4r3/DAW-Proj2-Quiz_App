import classes.QuizEngine;
import UI.Theme;
import UI.UserInterfaceManager;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

class main {
    public static void main(String[] args) {
        UIManager.put("Panel.background", Theme.VISIT_BG);
        UIManager.put("Label.foreground", Theme.SIMPLE_DARK_GRAY);
        UIManager.put("Label.font", Theme.FONT_BODY);
        UIManager.put("Button.font", Theme.FONT_BUTTON);

        SwingUtilities.invokeLater(() -> {
            QuizEngine quiz = new QuizEngine();
            new UserInterfaceManager(quiz);
        });
    }
}