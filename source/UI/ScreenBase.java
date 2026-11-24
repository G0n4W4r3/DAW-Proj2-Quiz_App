package UI;

import javax.swing.JPanel;
import java.awt.BorderLayout;

public abstract class ScreenBase extends JPanel {
    protected UsrIntManager manager;

    public ScreenBase(UsrIntManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());
        setBackground(ThemeStyle.VISIT_BG);
    }

    public abstract void onShow();
}