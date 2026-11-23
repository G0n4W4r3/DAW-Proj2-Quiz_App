package classes;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class QuestionBank {

    private static final String DEFAULT_PATH = "source/data/QuestionsDataBase.json";
    private Question[] questions;

    public QuestionBank() {
        try {
            this.questions = ParseQuestions(ReadFile(DEFAULT_PATH));
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load JSON for Question Bank... ", e);
        }
    }

    private String ReadFile(String path) throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(path)));
        return content.startsWith("\uFEFF") ? content.substring(1) : content;
    }

    private Question[] ParseQuestions(String jsonString) {
        JSONArray array = new JSONArray(jsonString);
        Question[] result = new Question[array.length()];
        for (int i = 0; i < array.length(); i++) {
            result[i] = ParseQuestion(array.getJSONObject(i));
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
}