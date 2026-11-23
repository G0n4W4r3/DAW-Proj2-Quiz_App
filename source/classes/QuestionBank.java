package classes;

import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class QuestionBank {
    private Question[] questions;

    public QuestionBank() {
        try {
            String jsonString = new String(Files.readAllBytes(Paths.get("source/data/QuestionsDataBase.json")));
            
            if (jsonString.startsWith("\uFEFF")) {
                jsonString = jsonString.substring(1);
            }

            JSONArray questionsArray = new JSONArray(jsonString);
            this.questions = new Question[questionsArray.length()];

            for (int i = 0; i < questionsArray.length(); i++) {
                JSONObject questionObj = questionsArray.getJSONObject(i);
                
                String questionText = questionObj.getString("question");
                String category = questionObj.getString("category");
                
                JSONObject answersObj = questionObj.getJSONObject("answers");
                
                Answer[] answers = new Answer[3];
                answers[0] = new Answer(answersObj.getString("A"));
                answers[1] = new Answer(answersObj.getString("B"));
                answers[2] = new Answer(answersObj.getString("C"));
                
                this.questions[i] = new Question(category, questionText, answers);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    
    public void PrintQuestionsAndAnswers(){
        for (Question question : questions) {
            System.out.println("-------------------------------------");
            System.out.println("Category: " + question.GetCategory());
            System.out.println("Question: " + question.GetContent());
            for (Answer answer : question.GetAnswers()) {
                System.out.println("> " + answer.GetAnswerContent());
            }
        }
    }
}