package classes;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class QuestionBank {

    private static final String DEFAULT_PATH = "source/data/QuestionsDataBase.json";
    private Question[] questions;

    public QuestionBank() {
        try {
            this.questions = ParseQuestions(ReadFile(DEFAULT_PATH));
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load JSON for Question Bank... ", exception);
        }
    }

    private String ReadFile(String path) throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(path)));
        return content.startsWith("\uFEFF") ? content.substring(1) : content;
    }

    private Question[] ParseQuestions(String jsonString) {
        JSONArray array = new JSONArray(jsonString);
        Question[] result = new Question[array.length()];
        for (int iter = 0; iter < array.length(); iter++) {
            result[iter] = ParseQuestion(array.getJSONObject(iter));
        }
        return result;
    }

    private Question ParseQuestion(JSONObject obj) {
        JSONObject answersObj = obj.getJSONObject("answers");
        Answer[] answers = {
            ParseAnswer(answersObj.getJSONObject("A")),
            ParseAnswer(answersObj.getJSONObject("B")),
            ParseAnswer(answersObj.getJSONObject("C"))
        };
        return new Question(obj.getString("category"), obj.getString("question"), answers);
    }

    private Answer ParseAnswer(JSONObject obj) {
        return new Answer(obj.getString("content"), obj.getBoolean("correct"));
    }

    public List<String> GetCategories() {
        Set<String> set = new LinkedHashSet<>();
        for (Question question : questions) {
            set.add(question.GetCategory());
        }
        return new ArrayList<>(set);
    }

    public int CountByCategory(String category) {
        int count = 0;
        for (Question q : questions) {
            if (q.GetCategory().equalsIgnoreCase(category)) {
                count++;
            }
        }
        return count;
    }

    public List<Question> GetRandomQuestions(String category, int amount) {
        List<Question> pool = new ArrayList<>();
        for (Question question : questions) {
            if (question.GetCategory().equalsIgnoreCase(category)) {
                pool.add(question);
            }
        }
        if (pool.size() < amount) {
            throw new IllegalArgumentException("Not enough questions in category " + category);
        }
        Collections.shuffle(pool);
        return pool.subList(0, amount);
    }
}