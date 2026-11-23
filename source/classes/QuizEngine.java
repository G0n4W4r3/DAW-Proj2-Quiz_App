package classes;

public class QuizEngine {
    private QuestionBank questionBank = new QuestionBank();
    public void QuizEngine(){
        questionBank.PrintQuestionsAndAnswers();
    }
}