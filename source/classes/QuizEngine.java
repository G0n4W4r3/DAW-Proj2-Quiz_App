package classes;

public class QuizEngine {
    private QuestionBank questionBank;
    public void QuizEngine(){
        questionBank = new QuestionBank();
        questionBank.PrintQuestionsAndAnswers();
    }
}