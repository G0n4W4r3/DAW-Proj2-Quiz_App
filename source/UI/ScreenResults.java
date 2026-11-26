package UI;

import classes.QuizEngine;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.Dimension;
import java.awt.GridBagLayout;

public class ScreenResults extends ScreenBase {

    public static final String TEXT_TITLE = "Resultat";
    public static final String TEXT_PLAY_AGAIN = "Tornar a jugar";
    public static final String TEXT_SEE_STATS = "Estadístiques";
    public static final String TEXT_EXIT = "Sortir";
    public static final String TEXT_SUMMARY_DATA = "Correctes: %d  |  Incorrectes: %d  |  Percentatge: %.2f%%";

    private final JLabel messageLabel;
    private final JLabel dataLabel;

    public ScreenResults(UsrIntManager manager) {
        super(manager);

        setLayout(new GridBagLayout());

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(ThemeStyle.VISIT_BG);

        JLabel title = UsrIntFactory.Title(TEXT_TITLE);
        title.setAlignmentX(CENTER_ALIGNMENT);

        messageLabel = UsrIntFactory.Subtitle(" ");
        messageLabel.setAlignmentX(CENTER_ALIGNMENT);
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        dataLabel = UsrIntFactory.Body(" ");
        dataLabel.setAlignmentX(CENTER_ALIGNMENT);
        dataLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.X_AXIS));
        buttonsPanel.setBackground(ThemeStyle.VISIT_BG);
        buttonsPanel.setAlignmentX(CENTER_ALIGNMENT);

        JButton playAgain = UsrIntFactory.PrimaryButton(TEXT_PLAY_AGAIN);
        playAgain.addActionListener(e -> manager.Show(UsrIntManager.SETUP));

        JButton seeStats = UsrIntFactory.SecondaryButton(TEXT_SEE_STATS);
        seeStats.addActionListener(e -> manager.Show(UsrIntManager.STATS));

        JButton exit = UsrIntFactory.SecondaryButton(TEXT_EXIT);
        exit.addActionListener(e -> System.exit(0));

        buttonsPanel.add(playAgain);
        buttonsPanel.add(Box.createRigidArea(new Dimension(15, 0)));
        buttonsPanel.add(seeStats);
        buttonsPanel.add(Box.createRigidArea(new Dimension(15, 0)));
        buttonsPanel.add(exit);

        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 40)));
        center.add(messageLabel);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(dataLabel);
        center.add(Box.createRigidArea(new Dimension(0, 50)));
        center.add(buttonsPanel);

        add(center);
    }

    @Override
    public void onShow() {
        QuizEngine engine = manager.GetEngine();
        
        messageLabel.setText(engine.GetResultMessage());
        
        dataLabel.setText(String.format(TEXT_SUMMARY_DATA,
                engine.GetCorrectCount(),
                engine.GetIncorrectCount(),
                engine.GetPercentage()));
    }
}