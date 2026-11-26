package classes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizEngine {

    private static final int MAX_CONSECUTIVE_ERRORS = 3;
    private static final int STREAK_BONUS_THRESHOLD = 3;
    private static final int STREAK_BONUS_POINTS = 5;

    public static final String TEXT_RESULT_PERFECT = "Perfecte! Ets un expert en mascotes!";
    public static final String TEXT_RESULT_HIGH = "Molt bé! Tens un gran coneixement sobre mascotes.";
    public static final String TEXT_RESULT_MID = "No està malament! Encara pots aprendre més.";
    public static final String TEXT_RESULT_LOW = "Cal practicar més! Les mascotes necessiten cura i atenció.";
    public static final String TEXT_RESULT_FORMAT = "%s (%.2f%% d'encerts)";
    
    public static final String TEXT_STATS_EMPTY = "<html><body>Encara no has jugat cap partida.</body></html>";
    public static final String TEXT_STATS_ROW = "Usuari: %s | Data: %s | Correctes: %d | Incorrectes: %d | Categoria: %s<br>";

    private final QuestionBank questionBank;
    private final List<GameRecord> history;

    private String username;
    private String category;
    private List<Question> session;
    private int index;
    private int correctCount;
    private int incorrectCount;
    private int consecutiveErrors;
    private int streak;
    private int bonusPoints;
    private boolean gameOver;
    private Answer[] shuffledAnswers;
    private int totalQuestions;

    public QuizEngine() {
        this.questionBank = new QuestionBank();
        this.history = new ArrayList<>();
    }

    public QuestionBank GetQuestionBank() {
        return questionBank;
    }

    public List<GameRecord> GetHistory() {
        return history;
    }

    public void StartGame(String username, String category, int amount) {
        this.username = username;
        this.category = category;
        
        int available = questionBank.CountByCategory(category);
        int safeAmount = Math.min(amount, available);
        
        this.totalQuestions = safeAmount;
        this.session = questionBank.GetRandomQuestions(category, safeAmount);
        this.index = 0;
        this.correctCount = 0;
        this.incorrectCount = 0;
        this.consecutiveErrors = 0;
        this.streak = 0;
        this.bonusPoints = 0;
        this.gameOver = false;
        ShuffleCurrentAnswers();
    }

    public void RestartGame() {
        StartGame(username, category, totalQuestions);
    }

    private void ShuffleCurrentAnswers() {
        Question q = GetCurrentQuestion();
        if (q == null) {
            shuffledAnswers = new Answer[0];
            return;
        }
        List<Answer> list = new ArrayList<>();
        Collections.addAll(list, q.GetAnswers());
        Collections.shuffle(list);
        shuffledAnswers = list.toArray(new Answer[0]);
    }

    public Question GetCurrentQuestion() {
        return (session != null && index < session.size()) ? session.get(index) : null;
    }

    public Answer[] GetCurrentAnswers() {
        return shuffledAnswers;
    }

    public int GetIndex() {
        return index;
    }

    public int GetTotal() {
        return session == null ? 0 : session.size();
    }

    public int GetCorrectCount() {
        return correctCount;
    }

    public int GetIncorrectCount() {
        return incorrectCount;
    }

    public int GetStreak() {
        return streak;
    }

    public int GetBonusPoints() {
        return bonusPoints;
    }

    public boolean IsGameOver() {
        return gameOver;
    }

    public String GetUsername() {
        return username;
    }

    public String GetCategory() {
        return category;
    }

    public boolean SubmitAnswer(int answerIndex) {
        if (gameOver) {
            return false;
        }
        if (answerIndex < 0 || answerIndex >= shuffledAnswers.length) {
            return false;
        }
        boolean isCorrect = shuffledAnswers[answerIndex].GetIsCorrect();
        if (isCorrect) {
            correctCount++;
            streak++;
            if (streak >= STREAK_BONUS_THRESHOLD) {
                bonusPoints += STREAK_BONUS_POINTS;
            }
            consecutiveErrors = 0;
        } else {
            incorrectCount++;
            consecutiveErrors++;
            streak = 0;
            if (consecutiveErrors >= MAX_CONSECUTIVE_ERRORS) {
                gameOver = true;
            }
        }
        return isCorrect;
    }

    public boolean Advance() {
        index++;
        if (index < session.size() && !gameOver) {
            ShuffleCurrentAnswers();
            return true;
        }
        return false;
    }

    public boolean IsFinished() {
        return gameOver || index >= session.size();
    }

    public double GetPercentage() {
        int total = correctCount + incorrectCount;
        return total == 0 ? 0 : (correctCount * 100.0) / total;
    }

    public String GetResultMessage() {
        double percentage = GetPercentage();
        String messageToShow;
        if (percentage == 100.0) {
            messageToShow = TEXT_RESULT_PERFECT;
        } else if (percentage >= 67.0) {
            messageToShow = TEXT_RESULT_HIGH;
        } else if (percentage >= 34.0) {
            messageToShow = TEXT_RESULT_MID;
        } else {
            messageToShow = TEXT_RESULT_LOW;
        }
        return String.format(TEXT_RESULT_FORMAT, messageToShow, percentage);
    }

    public void SaveRecord() {
        history.add(new GameRecord(username, correctCount, incorrectCount, category));
    }

    public String GetStatsText() {
        if (history.isEmpty()) {
            return TEXT_STATS_EMPTY;
        }
        StringBuilder builtString = new StringBuilder("<html><body>");
        for (GameRecord record : history) {
            builtString.append(String.format(TEXT_STATS_ROW,
                    record.GetUsername(),
                    record.GetFormattedDate(),
                    record.GetCorrect(),
                    record.GetIncorrect(),
                    record.GetCategory()));
        }
        builtString.append("</body></html>");
        return builtString.toString();
    }
}