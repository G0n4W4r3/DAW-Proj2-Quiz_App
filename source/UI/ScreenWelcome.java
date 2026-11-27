package UI;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.io.File;

public class ScreenWelcome extends ScreenBase {

    public static final String TEXT_TITLE = "Pet Quiz";
    public static final String TEXT_SUBTITLE = "Aprèn a cuidar la teva mascota";
    public static final String TEXT_START = "Començar";
    public static final String TEXT_EXIT = "Sortir";

    public ScreenWelcome(UsrIntManager manager) {
        super(manager);

        JLabel title = UsrIntFactory.Title(TEXT_TITLE);
        title.setHorizontalAlignment(JLabel.CENTER);
        headerPanel.add(title, BorderLayout.CENTER);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(ThemeStyle.VISIT_BG);

        JLabel logoLabel = new JLabel();
        File logoFile = new File("source/assets/logo-nous_colls.png");
        if (logoFile.exists()) {
            ImageIcon originalIcon = new ImageIcon(logoFile.getAbsolutePath());
            int w = (int)(originalIcon.getIconWidth() * 0.4);
            int h = (int)(originalIcon.getIconHeight() * 0.4);
            Image scaledImage = originalIcon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
            logoLabel.setIcon(new ImageIcon(scaledImage));
        }
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = UsrIntFactory.Subtitle(TEXT_SUBTITLE);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(Box.createVerticalGlue());
        center.add(logoLabel);
        center.add(Box.createRigidArea(new Dimension(0, 30)));
        center.add(subtitle);
        center.add(Box.createVerticalGlue());

        add(center, BorderLayout.CENTER);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonsPanel.setOpaque(false);

        JButton start = UsrIntFactory.PrimaryButton(TEXT_START);
        start.addActionListener(e -> manager.Show(UsrIntManager.SETUP));

        JButton exit = UsrIntFactory.SecondaryButton(TEXT_EXIT);
        exit.addActionListener(e -> System.exit(0));

        buttonsPanel.add(start);
        buttonsPanel.add(exit);

        JPanel footerWrapper = new JPanel(new GridBagLayout());
        footerWrapper.setOpaque(false);
        footerWrapper.add(buttonsPanel);
        footerPanel.add(footerWrapper, BorderLayout.CENTER);
    }

    @Override
    public void onShow() {
    }
}