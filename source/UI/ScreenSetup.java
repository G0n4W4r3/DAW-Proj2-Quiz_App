package UI;

import classes.QuizEngine;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.util.List;

public class ScreenSetup extends ScreenBase {

    public static final String TEXT_TITLE = "Configuració";
    public static final String TEXT_USERNAME_LABEL = "Nom d'usuari:";
    public static final String TEXT_CATEGORY_LABEL = "Categoria:";
    public static final String TEXT_AMOUNT_LABEL = "Nombre de preguntes (mín. 5):";
    public static final String TEXT_START_BUTTON = "Començar Quiz";
    public static final String TEXT_ERROR_USERNAME = "Introdueix un nom d'usuari.";
    public static final String TEXT_ERROR_AMOUNT_FORMAT = "Només hi ha %d preguntes en aquesta categoria.";

    private static final int MIN_QUESTIONS = 5;
    private static final int MAX_QUESTIONS = 50;

    private final JTextField nameField;
    private final JComboBox<String> categoryBox;
    private final JSpinner amountSpinner;
    private final JLabel errorLabel;

    public ScreenSetup(UsrIntManager manager) {
        super(manager);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(ThemeStyle.VISIT_BG);
        center.setBorder(BorderFactory.createEmptyBorder(50, 40, 40, 40));

        JLabel title = UsrIntFactory.Title(TEXT_TITLE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = new JTextField(15);
        nameField.setMaximumSize(new Dimension(300, 32));
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        categoryBox = new JComboBox<>();
        categoryBox.setMaximumSize(new Dimension(300, 32));
        categoryBox.setAlignmentX(Component.CENTER_ALIGNMENT);

        amountSpinner = new JSpinner(new SpinnerNumberModel(MIN_QUESTIONS, MIN_QUESTIONS, MAX_QUESTIONS, 1));
        amountSpinner.setMaximumSize(new Dimension(300, 32));
        amountSpinner.setAlignmentX(Component.CENTER_ALIGNMENT);

        errorLabel = new JLabel(" ");
        errorLabel.setForeground(Color.RED);
        errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton start = UsrIntFactory.PrimaryButton(TEXT_START_BUTTON);
        start.setAlignmentX(Component.CENTER_ALIGNMENT);
        start.addActionListener(e -> OnStart());

        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(UsrIntFactory.Body(TEXT_USERNAME_LABEL));
        center.add(nameField);
        center.add(Box.createRigidArea(new Dimension(0, 10)));
        center.add(UsrIntFactory.Body(TEXT_CATEGORY_LABEL));
        center.add(categoryBox);
        center.add(Box.createRigidArea(new Dimension(0, 10)));
        center.add(UsrIntFactory.Body(TEXT_AMOUNT_LABEL));
        center.add(amountSpinner);
        center.add(Box.createRigidArea(new Dimension(0, 10)));
        center.add(errorLabel);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(start);

        add(center, BorderLayout.CENTER);
    }

    private void OnStart() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            errorLabel.setText(TEXT_ERROR_USERNAME);
            return;
        }
        String category = (String) categoryBox.getSelectedItem();
        if (category == null) {
            return;
        }
        int amount = (Integer) amountSpinner.getValue();

        QuizEngine engine = manager.GetEngine();
        int available = engine.GetQuestionBank().CountByCategory(category);
        if (amount > available) {
            errorLabel.setText(String.format(TEXT_ERROR_AMOUNT_FORMAT, available));
            return;
        }

        engine.StartGame(name, category, amount);
        manager.Show(UsrIntManager.QUIZ);
    }

    @Override
    public void onShow() {
        QuizEngine engine = manager.GetEngine();
        List<String> categories = engine.GetQuestionBank().GetCategories();
        categoryBox.removeAllItems();
        for (String category : categories) {
            categoryBox.addItem(category);
        }
        errorLabel.setText(" ");
    }
}