package classes;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizEngine {

    private static final String RECORDS_PATH = "source/data/RecordsDataBase.json";
    private static final int MAX_CONSECUTIVE_ERRORS = 3;
    private static final int STREAK_BONUS_THRESHOLD = 3;
    private static final int STREAK_BONUS_POINTS = 5;

    public static final String TEXT_RESULT_PERFECT = "Perfecte! Ets un expert en mascotes!";
    public static final String TEXT_RESULT_HIGH = "Molt bé! Tens un gran coneixement sobre mascotes.";
    public static final String TEXT_RESULT_MID = "No està malament! Encara pots aprendre més.";
    public static final String TEXT_RESULT_LOW = "Cal practicar més! Les mascotes necessiten cura i atenció.";
    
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
        LoadRecords();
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
        if (percentage == 100.0) {
            return TEXT_RESULT_PERFECT;
        } else if (percentage >= 67.0) {
            return TEXT_RESULT_HIGH;
        } else if (percentage >= 34.0) {
            return TEXT_RESULT_MID;
        } else {
            return TEXT_RESULT_LOW;
        }
    }

    public void SaveRecord() {
        history.add(new GameRecord(username, correctCount, incorrectCount, category));
        WriteRecords();
    }

    private void LoadRecords() {
        Path path = Paths.get(RECORDS_PATH);
        if (!Files.exists(path)) {
            return;
        }
        try {
            String content = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
            if (content.startsWith("\uFEFF")) {
                content = content.substring(1);
            }
            if (content.trim().isEmpty()) {
                return;
            }
            JSONArray array = new JSONArray(content);
            for (int iter = 0; iter < array.length(); iter++) {
                JSONObject obj = array.getJSONObject(iter);
                history.add(new GameRecord(
                        obj.getString("username"),
                        obj.getString("date"),
                        obj.getInt("correct"),
                        obj.getInt("incorrect"),
                        obj.getString("category")
                ));
            }
        } catch (Exception exception) {
            System.err.println("[QuizEngine] Error loading records: " + exception.getMessage());
        }
    }

    private void WriteRecords() {
        try {
            Path path = Paths.get(RECORDS_PATH);
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            JSONArray array = new JSONArray();
            for (GameRecord record : history) {
                JSONObject obj = new JSONObject();
                obj.put("username", record.GetUsername());
                obj.put("date", record.GetFormattedDate());
                obj.put("correct", record.GetCorrect());
                obj.put("incorrect", record.GetIncorrect());
                obj.put("category", record.GetCategory());
                array.put(obj);
            }
            Files.write(path, array.toString(4).getBytes(StandardCharsets.UTF_8));
        } catch (IOException exception) {
            System.err.println("[QuizEngine] Error saving records: " + exception.getMessage());
        }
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