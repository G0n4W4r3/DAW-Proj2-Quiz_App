package UI;

import classes.Answer;
import classes.Question;
import classes.QuizEngine;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagLayout;

public class ScreenQuiz extends ScreenBase {

    public static final String TEXT_PROGRESS = "Pregunta %d/%d  |  Racha: %d";
    public static final String TEXT_CORRECT = "Correcte!";
    public static final String TEXT_INCORRECT = "Incorrecte.";
    public static final String TEXT_QUESTION_WRAP = "<html><div style='text-align:center;'>%s</div></html>";
    public static final String TEXT_ANSWER_WRAP = "<html><div style='width:450px;text-align:center;'>%s</div></html>";
    
    public static final String TEXT_RETRY = "Reintentar";
    public static final String TEXT_EXIT = "Sortir";
    
    public static final String TEXT_CONFIRM_TITLE = "Confirmar reintent";
    public static final String TEXT_CONFIRM_MESSAGE = "<html><div style='text-align:center;'>Estàs segur que vols reiniciar la partida?<br>Perdràs el progrés actual.</div></html>";
    public static final String TEXT_CONFIRM_YES = "Sí, reintentar";
    public static final String TEXT_CONFIRM_SETUP = "Tornar a la configuració";
    public static final String TEXT_CONFIRM_NO = "Cancel·lar";

    private static final int FEEDBACK_DELAY_MS = 1200;

    private final JLabel progressLabel;
    private final JLabel questionLabel;
    private final JLabel feedbackLabel;
    private final JButton[] answerButtons;
    private boolean answersLocked;

    public ScreenQuiz(UsrIntManager manager) {
        super(manager);

        progressLabel = UsrIntFactory.Subtitle(" ");
        progressLabel.setHorizontalAlignment(JLabel.CENTER);
        headerPanel.add(progressLabel, BorderLayout.CENTER);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(ThemeStyle.VISIT_BG);
        center.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        questionLabel = UsrIntFactory.Title(" ");
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        questionLabel.setMaximumSize(new Dimension(750, 120));

        feedbackLabel = UsrIntFactory.Body(" ");
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        answerButtons = new JButton[3];
        for (int iter = 0; iter < answerButtons.length; iter++) {
            final int idx = iter;
            answerButtons[iter] = UsrIntFactory.OutlineButton(" ");
            answerButtons[iter].setAlignmentX(Component.CENTER_ALIGNMENT);
            answerButtons[iter].setMaximumSize(new Dimension(600, 70));
            answerButtons[iter].addActionListener(e -> OnAnswerClick(idx));
        }

        center.add(Box.createVerticalGlue());
        center.add(questionLabel);
        center.add(Box.createRigidArea(new Dimension(0, 30)));
        
        for (JButton b : answerButtons) {
            center.add(b);
            center.add(Box.createRigidArea(new Dimension(0, 15)));
        }
        
        center.add(Box.createRigidArea(new Dimension(0, 15)));
        center.add(feedbackLabel);
        center.add(Box.createVerticalGlue());

        add(center, BorderLayout.CENTER);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonsPanel.setOpaque(false);

        JButton retryButton = UsrIntFactory.SecondaryButton(TEXT_RETRY);
        retryButton.addActionListener(e -> OnRetryClick());

        JButton exitButton = UsrIntFactory.SecondaryButton(TEXT_EXIT);
        exitButton.addActionListener(e -> System.exit(0));

        buttonsPanel.add(retryButton);
        buttonsPanel.add(exitButton);

        JPanel footerWrapper = new JPanel(new GridBagLayout());
        footerWrapper.setOpaque(false);
        footerWrapper.add(buttonsPanel);
        footerPanel.add(footerWrapper, BorderLayout.CENTER);
    }

    @Override
    public void onShow() {
        RenderCurrentQuestion();
    }

    private void RenderCurrentQuestion() {
        QuizEngine engine = manager.GetEngine();
        Question currentQuestion = engine.GetCurrentQuestion();
        if (currentQuestion == null) {
            FinishGame();
            return;
        }

        progressLabel.setText(String.format(TEXT_PROGRESS,
                engine.GetIndex() + 1, engine.GetTotal(), engine.GetStreak()));
        
        questionLabel.setText(String.format(TEXT_QUESTION_WRAP, currentQuestion.GetContent()));
        feedbackLabel.setText(" ");
        
        answersLocked = false;

        Answer[] answers = engine.GetCurrentAnswers();
        for (int iter = 0; iter < answerButtons.length; iter++) {
            answerButtons[iter].setText(String.format(TEXT_ANSWER_WRAP, answers[iter].GetAnswerContent()));
            UsrIntFactory.ResetAnswerButton(answerButtons[iter]);
            UsrIntFactory.SetHoverEnabled(answerButtons[iter], true); // Hover activo
            answerButtons[iter].setEnabled(true);
        }
        
        questionLabel.revalidate();
        questionLabel.repaint();
    }

    private void OnAnswerClick(int idx) {
        if (answersLocked) {
            return;
        }
        answersLocked = true;

        QuizEngine engine = manager.GetEngine();
        boolean correct = engine.SubmitAnswer(idx);

        feedbackLabel.setText(correct ? TEXT_CORRECT : TEXT_INCORRECT);

        Answer[] answers = engine.GetCurrentAnswers();
        for (int i = 0; i < answers.length; i++) {
            // Desactivamos el hover para que no parpadee cuando el ratón pase por encima
            UsrIntFactory.SetHoverEnabled(answerButtons[i], false); 
            
            if (answers[i].GetIsCorrect()) {
                UsrIntFactory.MarkAnswerCorrect(answerButtons[i]);
            } else if (i == idx) {
                UsrIntFactory.MarkAnswerIncorrect(answerButtons[i]);
            } else {
                UsrIntFactory.ResetAnswerButton(answerButtons[i]);
            }
        }

        Timer timer = new Timer(FEEDBACK_DELAY_MS, e -> {
            if (engine.IsFinished()) {
                FinishGame();
            } else {
                engine.Advance();
                RenderCurrentQuestion();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void OnRetryClick() {
        JDialog dialog = new JDialog((Frame) javax.swing.SwingUtilities.getWindowAncestor(this), TEXT_CONFIRM_TITLE, true);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(ThemeStyle.VISIT_BG);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(ThemeStyle.VISIT_BG);
        content.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel messageLabel = UsrIntFactory.Subtitle(TEXT_CONFIRM_MESSAGE);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonsPanel.setBackground(ThemeStyle.VISIT_BG);
        buttonsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton yesButton = UsrIntFactory.PrimaryButton(TEXT_CONFIRM_YES);
        yesButton.addActionListener(e -> {
            dialog.dispose();
            manager.GetEngine().RestartGame();
            RenderCurrentQuestion();
        });

        JButton setupButton = UsrIntFactory.SecondaryButton(TEXT_CONFIRM_SETUP);
        setupButton.addActionListener(e -> {
            dialog.dispose();
            manager.Show(UsrIntManager.SETUP);
        });

        JButton noButton = UsrIntFactory.SecondaryButton(TEXT_CONFIRM_NO);
        noButton.addActionListener(e -> dialog.dispose());

        buttonsPanel.add(yesButton);
        buttonsPanel.add(setupButton);
        buttonsPanel.add(noButton);

        content.add(messageLabel);
        content.add(Box.createRigidArea(new Dimension(0, 30)));
        content.add(buttonsPanel);

        dialog.add(content, BorderLayout.CENTER);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void FinishGame() {
        QuizEngine engine = manager.GetEngine();
        engine.SaveRecord();
        manager.Show(UsrIntManager.RESULT);
    }
}