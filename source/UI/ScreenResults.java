package UI;

import classes.QuizEngine;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;

public class ScreenResults extends ScreenBase {

    public static final String TEXT_TITLE = "Resultat";
    public static final String TEXT_PLAY_AGAIN = "Tornar a jugar";
    public static final String TEXT_SEE_STATS = "Veure Estadístiques";
    public static final String TEXT_SUMMARY = "<html><div style='text-align:center;'>%s<br>Correctes: %d  Incorrectes: %d</div></html>";

    private final JLabel messageLabel;

    public ScreenResults(UsrIntManager manager) {
        super(manager);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(ThemeStyle.VISIT_BG);
        center.setBorder(BorderFactory.createEmptyBorder(60, 40, 40, 40));

        JLabel title = UsrIntFactory.Title(TEXT_TITLE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        messageLabel = UsrIntFactory.Subtitle(" ");
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton playAgain = UsrIntFactory.PrimaryButton(TEXT_PLAY_AGAIN);
        playAgain.setAlignmentX(Component.CENTER_ALIGNMENT);
        playAgain.addActionListener(e -> manager.Show(UsrIntManager.SETUP));

        JButton seeStats = UsrIntFactory.SecondaryButton(TEXT_SEE_STATS);
        seeStats.setAlignmentX(Component.CENTER_ALIGNMENT);
        seeStats.addActionListener(e -> manager.Show(UsrIntManager.STATS));

        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(messageLabel);
        center.add(Box.createRigidArea(new Dimension(0, 30)));
        center.add(playAgain);
        center.add(Box.createRigidArea(new Dimension(0, 10)));
        center.add(seeStats);

        add(center, BorderLayout.CENTER);
    }

    @Override
    public void onShow() {
        QuizEngine engine = manager.GetEngine();
        messageLabel.setText(String.format(TEXT_SUMMARY,
                engine.GetResultMessage(),
                engine.GetCorrectCount(),
                engine.GetIncorrectCount()));
    }
}