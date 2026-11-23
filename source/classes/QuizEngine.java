package classes;

public class QuizEngine {
    private QuestionBank questionBank;
    public QuizEngine(){
        questionBank = new QuestionBank();
        questionBank.PrintQuestionsAndAnswers();
    }
}