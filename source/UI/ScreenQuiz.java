package UI;

import classes.Answer;
import classes.Question;
import classes.QuizEngine;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;

public class ScreenQuiz extends ScreenBase {

    public static final String TEXT_PROGRESS = "Pregunta %d/%d  |  Racha: %d";
    public static final String TEXT_CORRECT = "Correcte!";
    public static final String TEXT_INCORRECT = "Incorrecte.";
    public static final String TEXT_QUESTION_WRAP = "<html><div style='width:500px;text-align:center;'>%s</div></html>";

    private static final int FEEDBACK_DELAY_MS = 1200;

    private final JLabel progressLabel;
    private final JLabel questionLabel;
    private final JLabel feedbackLabel;
    private final JButton[] answerButtons;

    public ScreenQuiz(UsrIntManager manager) {
        super(manager);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(ThemeStyle.VISIT_BG);
        center.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        progressLabel = UsrIntFactory.Subtitle(" ");
        progressLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        questionLabel = UsrIntFactory.Title(" ");
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        feedbackLabel = UsrIntFactory.Body(" ");
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        answerButtons = new JButton[3];
        for (int i = 0; i < answerButtons.length; i++) {
            final int idx = i;
            answerButtons[i] = UsrIntFactory.OutlineButton(" ");
            answerButtons[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            answerButtons[i].addActionListener(e -> OnAnswerClick(idx));
        }

        center.add(progressLabel);
        center.add(Box.createRigidArea(new Dimension(0, 10)));
        center.add(questionLabel);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        for (JButton b : answerButtons) {
            center.add(b);
            center.add(Box.createRigidArea(new Dimension(0, 8)));
        }
        center.add(Box.createRigidArea(new Dimension(0, 10)));
        center.add(feedbackLabel);

        add(center, BorderLayout.CENTER);
    }

    @Override
    public void onShow() {
        RenderCurrentQuestion();
    }

    private void RenderCurrentQuestion() {
        QuizEngine engine = manager.GetEngine();
        Question q = engine.GetCurrentQuestion();
        if (q == null) {
            FinishGame();
            return;
        }

        progressLabel.setText(String.format(TEXT_PROGRESS,
                engine.GetIndex() + 1, engine.GetTotal(), engine.GetStreak()));
        questionLabel.setText(String.format(TEXT_QUESTION_WRAP, q.GetContent()));
        feedbackLabel.setText(" ");

        Answer[] answers = q.GetAnswers();
        for (int i = 0; i < answerButtons.length; i++) {
            answerButtons[i].setText(answers[i].GetAnswerContent());
            answerButtons[i].setEnabled(true);
        }
    }

    private void OnAnswerClick(int idx) {
        QuizEngine engine = manager.GetEngine();
        boolean correct = engine.SubmitAnswer(idx);

        feedbackLabel.setText(correct ? TEXT_CORRECT : TEXT_INCORRECT);
        for (JButton b : answerButtons) {
            b.setEnabled(false);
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

    private void FinishGame() {
        QuizEngine engine = manager.GetEngine();
        engine.SaveRecord();
        manager.Show(UsrIntManager.RESULT);
    }
}