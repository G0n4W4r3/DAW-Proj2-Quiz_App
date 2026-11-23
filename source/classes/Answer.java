package classes;

public class Answer {
    private String content;
    private Boolean correct;

    public String GetAnswerContent(){
        return content;
    }

    public Boolean GetIsCorrect(){
        return correct;
    }

    public Answer(String newAnswerContent, Boolean newIsCorrect) {
        this.content = newAnswerContent;
        this.correct = newIsCorrect;
    }
}