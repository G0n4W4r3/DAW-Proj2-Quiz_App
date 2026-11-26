package UI;

import classes.QuizEngine;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;

public class ScreenStats extends ScreenBase {

    public static final String TEXT_TITLE = "Estadístiques";
    public static final String TEXT_SETUP = "Configuració";
    public static final String TEXT_EXIT = "Sortir";

    private final JTextPane statsPane;

    public ScreenStats(UsrIntManager manager) {
        super(manager);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(ThemeStyle.VISIT_BG);
        center.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = UsrIntFactory.Title(TEXT_TITLE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        statsPane = new JTextPane();
        statsPane.setContentType("text/html");
        statsPane.setEditable(false);
        statsPane.setBackground(ThemeStyle.VISIT_BG);
        statsPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(statsPane);
        scroll.setAlignmentX(Component.CENTER_ALIGNMENT);
        scroll.setBorder(BorderFactory.createLineBorder(ThemeStyle.TABLE_BORDER, 1, true));
        
        JPanel tableContainer = new JPanel(new BorderLayout());
        tableContainer.setBackground(ThemeStyle.VISIT_BG);
        tableContainer.setAlignmentX(Component.CENTER_ALIGNMENT);
        tableContainer.setPreferredSize(new Dimension(600, 250));
        tableContainer.setMaximumSize(new Dimension(600, 250));
        tableContainer.add(scroll, BorderLayout.CENTER);

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.X_AXIS));
        buttonsPanel.setBackground(ThemeStyle.VISIT_BG);
        buttonsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton goToSetup = UsrIntFactory.PrimaryButton(TEXT_SETUP);
        goToSetup.addActionListener(e -> manager.Show(UsrIntManager.SETUP));

        JButton exit = UsrIntFactory.SecondaryButton(TEXT_EXIT);
        exit.addActionListener(e -> System.exit(0));

        buttonsPanel.add(goToSetup);
        buttonsPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        buttonsPanel.add(exit);

        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(tableContainer);
        center.add(Box.createRigidArea(new Dimension(0, 30)));
        center.add(buttonsPanel);

        add(center, BorderLayout.CENTER);
    }

    @Override
    public void onShow() {
        QuizEngine engine = manager.GetEngine();
        String rawHtml = engine.GetStatsText();

        String fontName = ThemeStyle.FONT_BODY.getFamily();
        int fontSize = ThemeStyle.FONT_BODY.getSize();
        String textColorHex = String.format("#%02x%02x%02x",
                ThemeStyle.SIMPLE_DARK_GRAY.getRed(),
                ThemeStyle.SIMPLE_DARK_GRAY.getGreen(),
                ThemeStyle.SIMPLE_DARK_GRAY.getBlue());

        String styledHtml = rawHtml.replace("<html>",
                "<html><head><style>" +
                "body { font-family: '" + fontName + "'; font-size: " + fontSize + "px; color: " + textColorHex + "; }" +
                "</style></head><body>");

        statsPane.setText(styledHtml);
        statsPane.setCaretPosition(0);
    }
}