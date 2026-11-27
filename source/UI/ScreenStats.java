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
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;

public class ScreenStats extends ScreenBase {

    public static final String TEXT_TITLE = "Estadístiques";
    public static final String TEXT_SETUP = "Configuració";
    public static final String TEXT_EXIT = "Sortir";

    private final JTextPane statsPane;

    public ScreenStats(UsrIntManager manager) {
        super(manager);

        JLabel title = UsrIntFactory.Title(TEXT_TITLE);
        title.setHorizontalAlignment(JLabel.CENTER);
        headerPanel.add(title, BorderLayout.CENTER);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(ThemeStyle.VISIT_BG);

        statsPane = new JTextPane();
        statsPane.setContentType("text/html");
        statsPane.setEditable(false);
        statsPane.setBackground(ThemeStyle.VISIT_BG);
        statsPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(statsPane);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        
        JPanel tableContainer = UsrIntFactory.CardPanel();
        tableContainer.setLayout(new BorderLayout());
        tableContainer.setPreferredSize(new Dimension(650, 300));
        tableContainer.setMaximumSize(new Dimension(650, 300));
        tableContainer.add(scroll, BorderLayout.CENTER);

        centerWrapper.add(tableContainer);
        add(centerWrapper, BorderLayout.CENTER);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonsPanel.setOpaque(false);

        JButton goToSetup = UsrIntFactory.PrimaryButton(TEXT_SETUP);
        goToSetup.addActionListener(e -> manager.Show(UsrIntManager.SETUP));

        JButton exit = UsrIntFactory.SecondaryButton(TEXT_EXIT);
        exit.addActionListener(e -> System.exit(0));

        buttonsPanel.add(goToSetup);
        buttonsPanel.add(exit);

        JPanel footerWrapper = new JPanel(new GridBagLayout());
        footerWrapper.setOpaque(false);
        footerWrapper.add(buttonsPanel);
        footerPanel.add(footerWrapper, BorderLayout.CENTER);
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