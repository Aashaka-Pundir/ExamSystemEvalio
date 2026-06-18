package question;

import java.util.ArrayList;

public class Question {
    protected String questionText;
    protected String correctAnswer;
    protected String type;

    public Question(String questionText, String correctAnswer, String type) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        this.type = type;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getQuestionType() {
        return type;
    }

    public ArrayList<String> getOptions() {
        return new ArrayList<String>();
    }
}
