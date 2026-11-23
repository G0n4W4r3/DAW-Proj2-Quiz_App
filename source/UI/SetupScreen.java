package UI;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;

public class SetupScreen extends BaseInterface {
    public SetupScreen(UserInterfaceManager manager) {
        super(manager);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(Theme.VISIT_BG);
        center.setBorder(javax.swing.BorderFactory.createEmptyBorder(70, 40, 40, 40));

        JLabel title = UiFactory.title("Configuració");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = UiFactory.subtitle("Tria categoria i nombre de preguntes");
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton start = UiFactory.primaryButton("Començar Quiz");
        start.setAlignmentX(Component.CENTER_ALIGNMENT);
        start.addActionListener(e -> manager.show(UserInterfaceManager.QUIZ));

        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 10)));
        center.add(subtitle);
        center.add(Box.createRigidArea(new Dimension(0, 36)));
        center.add(start);

        add(center, BorderLayout.CENTER);
    }

    @Override
    public void onShow() {
    }
}