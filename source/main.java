import classes.QuizEngine;
import UI.UsrIntManager;
import javax.swing.SwingUtilities;

class main {
    public static void main() {
        SwingUtilities.invokeLater(() -> {
            new UsrIntManager(new QuizEngine());
        });
    }
}