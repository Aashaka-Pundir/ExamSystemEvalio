package question;

import java.util.ArrayList;

public class ObjectiveQuestion extends Question {
    private ArrayList<String> options;

    public ObjectiveQuestion(String questionText, ArrayList<String> options, String correctAnswer) {
        super(questionText, correctAnswer, "MCQ");
        this.options = options;
    }

    public ArrayList<String> getOptions() {
        return options;
    }
}
