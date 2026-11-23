package classes;

public class Question {
    private String category;
    private String content;
    private Answer[] answers;
    public void Question(String newCategory, String newContent, Answer[] newAnswers){
        category = newCategory;
        content = newContent;
        answers = newAnswers;
    }
}