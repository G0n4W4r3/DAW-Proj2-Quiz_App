package UI;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;

public abstract class ScreenBase extends JPanel {
    protected UsrIntManager manager;
    protected JPanel headerPanel;
    protected JPanel footerPanel;

    public ScreenBase(UsrIntManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());
        setBackground(ThemeStyle.VISIT_BG);

        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ThemeStyle.BACK_BRIGHTER_BROWN);
        headerPanel.setPreferredSize(new Dimension(0, 90));

        footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(ThemeStyle.BACK_BRIGHTER_BROWN);
        footerPanel.setPreferredSize(new Dimension(0, 70));

        add(headerPanel, BorderLayout.NORTH);
        add(footerPanel, BorderLayout.SOUTH);
    }

    public abstract void onShow();
}