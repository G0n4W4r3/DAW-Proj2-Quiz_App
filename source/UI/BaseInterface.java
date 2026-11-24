package UI;

import javax.swing.JPanel;
import java.awt.BorderLayout;

public abstract class BaseInterface extends JPanel {
    protected UsrIntManager manager;

    public BaseInterface(UsrIntManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());
        setBackground(Theme.VISIT_BG);
    }

    public abstract void onShow();
}