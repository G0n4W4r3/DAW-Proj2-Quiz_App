package classes;

public class Question {
    private String category;
    private String content;
    private Answer[] answers;

    public String GetCategory(){
        return category;
    }

    public String GetContent(){
        return content;
    }

    public Answer[] GetAnswers(){
        return answers;
    }

    public Question(String newCategory, String newContent, Answer[] newAnswers) {
        this.category = newCategory;
        this.content = newContent;
        this.answers = newAnswers;
    }
}