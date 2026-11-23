package classes;

public class Answer {
    private String content;

    public String GetAnswerContent(){
        return content;
    }

    public Answer(String newAnswerContent) {
        this.content = newAnswerContent;
    }
}