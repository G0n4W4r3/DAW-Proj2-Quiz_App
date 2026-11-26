package UI;

import classes.QuizEngine;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.util.List;

public class ScreenSetup extends ScreenBase {

    public static final String TEXT_TITLE = "Configuració";
    public static final String TEXT_USERNAME_LABEL = "Nom d'usuari:";
    public static final String TEXT_CATEGORY_LABEL = "Categoria:";
    public static final String TEXT_AMOUNT_LABEL = "Nombre de preguntes:";
    public static final String TEXT_START_BUTTON = "Començar Quiz";
    public static final String TEXT_STATS_BUTTON = "Estadístiques";
    public static final String TEXT_BACK_BUTTON = "Menú principal";
    public static final String TEXT_EXIT_BUTTON = "Sortir";
    public static final String TEXT_ERROR_USERNAME = "Introdueix un nom d'usuari.";
    public static final String TEXT_ERROR_AMOUNT_FORMAT = "Només hi ha %d preguntes en aquesta categoria.";

    private static final int MIN_QUESTIONS = 5;
    private static final int FORM_WIDTH = 350;

    private final JTextField nameField;
    private final JComboBox<String> categoryBox;
    private final JSpinner amountSpinner;
    private final JLabel errorLabel;

    public ScreenSetup(UsrIntManager manager) {
        super(manager);

        setLayout(new GridBagLayout());

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(ThemeStyle.VISIT_BG);

        JLabel title = UsrIntFactory.Title(TEXT_TITLE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(ThemeStyle.VISIT_BG);
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.setMaximumSize(new Dimension(FORM_WIDTH, 250));
        formPanel.setPreferredSize(new Dimension(FORM_WIDTH, 250));

        JLabel nameLabel = UsrIntFactory.Body(TEXT_USERNAME_LABEL);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        nameField = new JTextField(15);
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        nameField.setMaximumSize(new Dimension(FORM_WIDTH, 32));
        UsrIntFactory.StyleTextField(nameField);

        JLabel categoryLabel = UsrIntFactory.Body(TEXT_CATEGORY_LABEL);
        categoryLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        categoryBox = new JComboBox<>();
        categoryBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        categoryBox.setMaximumSize(new Dimension(FORM_WIDTH, 32));
        categoryBox.addActionListener(e -> UpdateMaxAmount());
        UsrIntFactory.StyleComboBox(categoryBox);

        JLabel amountLabel = UsrIntFactory.Body(TEXT_AMOUNT_LABEL);
        amountLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        amountSpinner = new JSpinner(new SpinnerNumberModel(MIN_QUESTIONS, MIN_QUESTIONS, 100, 1));
        amountSpinner.setAlignmentX(Component.LEFT_ALIGNMENT);
        amountSpinner.setMaximumSize(new Dimension(FORM_WIDTH, 32));
        UsrIntFactory.StyleSpinner(amountSpinner);

        errorLabel = new JLabel(" ");
        errorLabel.setForeground(Color.RED);
        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(nameLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        formPanel.add(nameField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        formPanel.add(categoryLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        formPanel.add(categoryBox);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        formPanel.add(amountLabel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        formPanel.add(amountSpinner);
        formPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        formPanel.add(errorLabel);

        JButton start = UsrIntFactory.PrimaryButton(TEXT_START_BUTTON);
        start.setAlignmentX(Component.CENTER_ALIGNMENT);
        start.addActionListener(e -> OnStart());

        JPanel secondaryButtons = new JPanel();
        secondaryButtons.setLayout(new BoxLayout(secondaryButtons, BoxLayout.X_AXIS));
        secondaryButtons.setBackground(ThemeStyle.VISIT_BG);
        secondaryButtons.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton stats = UsrIntFactory.SecondaryButton(TEXT_STATS_BUTTON);
        stats.addActionListener(e -> manager.Show(UsrIntManager.STATS));

        JButton back = UsrIntFactory.SecondaryButton(TEXT_BACK_BUTTON);
        back.addActionListener(e -> manager.Show(UsrIntManager.WELCOME));

        JButton exit = UsrIntFactory.SecondaryButton(TEXT_EXIT_BUTTON);
        exit.addActionListener(e -> System.exit(0));

        secondaryButtons.add(stats);
        secondaryButtons.add(Box.createRigidArea(new Dimension(10, 0)));
        secondaryButtons.add(back);
        secondaryButtons.add(Box.createRigidArea(new Dimension(10, 0)));
        secondaryButtons.add(exit);

        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 30)));
        center.add(formPanel);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(start);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(secondaryButtons);

        add(center);
    }

    private void UpdateMaxAmount() {
        String category = (String) categoryBox.getSelectedItem();
        if (category == null) return;

        QuizEngine engine = manager.GetEngine();
        int available = engine.GetQuestionBank().CountByCategory(category);
        
        SpinnerNumberModel model = (SpinnerNumberModel) amountSpinner.getModel();
        
        int newMin = Math.min(MIN_QUESTIONS, available);
        if (newMin < 1) newMin = 1;
        
        int newMax = Math.max(available, newMin);
        
        model.setMinimum(newMin);
        model.setMaximum(newMax);
        
        int currentValue = (Integer) model.getValue();
        if (currentValue > newMax) {
            model.setValue(newMax);
        } else if (currentValue < newMin) {
            model.setValue(newMin);
        }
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
        UpdateMaxAmount();
        errorLabel.setText(" ");
    }
}