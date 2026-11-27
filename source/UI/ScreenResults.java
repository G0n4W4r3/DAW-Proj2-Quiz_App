package UI;

import classes.QuizEngine;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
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

        JLabel title = UsrIntFactory.Title(TEXT_TITLE);
        title.setHorizontalAlignment(JLabel.CENTER);
        headerPanel.add(title, BorderLayout.CENTER);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(ThemeStyle.VISIT_BG);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(ThemeStyle.VISIT_BG);

        messageLabel = UsrIntFactory.Subtitle(" ");
        messageLabel.setAlignmentX(CENTER_ALIGNMENT);
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        dataLabel = UsrIntFactory.Body(" ");
        dataLabel.setAlignmentX(CENTER_ALIGNMENT);
        dataLabel.setHorizontalAlignment(SwingConstants.CENTER);

        center.add(messageLabel);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(dataLabel);

        centerWrapper.add(center);
        add(centerWrapper, BorderLayout.CENTER);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonsPanel.setOpaque(false);

        JButton playAgain = UsrIntFactory.PrimaryButton(TEXT_PLAY_AGAIN);
        playAgain.addActionListener(e -> manager.Show(UsrIntManager.SETUP));

        JButton seeStats = UsrIntFactory.SecondaryButton(TEXT_SEE_STATS);
        seeStats.addActionListener(e -> manager.Show(UsrIntManager.STATS));

        JButton exit = UsrIntFactory.SecondaryButton(TEXT_EXIT);
        exit.addActionListener(e -> System.exit(0));

        buttonsPanel.add(playAgain);
        buttonsPanel.add(seeStats);
        buttonsPanel.add(exit);

        JPanel footerWrapper = new JPanel(new GridBagLayout());
        footerWrapper.setOpaque(false);
        footerWrapper.add(buttonsPanel);
        footerPanel.add(footerWrapper, BorderLayout.CENTER);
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