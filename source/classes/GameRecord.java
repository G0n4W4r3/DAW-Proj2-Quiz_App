package classes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private final String username;
    private final LocalDateTime finishedAt;
    private final int correct;
    private final int incorrect;
    private final String category;

    public GameRecord(String username, int correct, int incorrect, String category) {
        this.username = username;
        this.correct = correct;
        this.incorrect = incorrect;
        this.category = category;
        this.finishedAt = LocalDateTime.now();
    }

    public String GetUsername() {
        return username;
    }

    public int GetCorrect() {
        return correct;
    }

    public int GetIncorrect() {
        return incorrect;
    }

    public String GetCategory() {
        return category;
    }

    public LocalDateTime GetFinishedAt() {
        return finishedAt;
    }

    public String GetFormattedDate() {
        return finishedAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }
}