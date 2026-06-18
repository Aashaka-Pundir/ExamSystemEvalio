package question;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class QuestionStorage {
    private static final String FILE_NAME = "questions.txt";

    public ArrayList<Question> loadQuestions() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            createDefaultQuestionFile();
        }

        ArrayList<Question> questions = new ArrayList<Question>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 2) {
                    if (parts[0].equals("MCQ") && parts.length >= 7) {
                        ArrayList<String> options = new ArrayList<String>();
                        options.add(parts[2]);
                        options.add(parts[3]);
                        options.add(parts[4]);
                        options.add(parts[5]);
                        questions.add(new ObjectiveQuestion(parts[1], options, parts[6]));
                    } else if (parts[0].equals("DESC")) {
                        questions.add(new DescriptiveQuestion(parts[1]));
                    } else if (parts[0].equals("OBJECTIVE") && parts.length >= 4) {
                        ArrayList<String> options = new ArrayList<String>();
                        String[] optionParts = parts[2].split(",");
                        for (int i = 0; i < optionParts.length; i++) {
                            options.add(optionParts[i]);
                        }
                        questions.add(new ObjectiveQuestion(parts[1], options, parts[3]));
                    } else if (parts[0].equals("DESCRIPTIVE") && parts.length >= 2) {
                        questions.add(new DescriptiveQuestion(parts[1]));
                    }
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Could not load questions.");
        }

        return questions;
    }

    // Create sample questions so project can run directly
    private void createDefaultQuestionFile() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            writer.write("MCQ|What is the capital of India?|Delhi|Mumbai|Kolkata|Chennai|Delhi\n");
            writer.write("MCQ|Which data structure uses FIFO?|Stack|Queue|Tree|Graph|Queue\n");
            writer.write("DESC|What is crash recovery in simple words?\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not create default question file.");
        }
    }

    public boolean saveMcqQuestion(String question, String opt1, String opt2, String opt3, String opt4, String correctAnswer) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
            writer.write("MCQ|" + question + "|" + opt1 + "|" + opt2 + "|" + opt3 + "|" + opt4 + "|" + correctAnswer);
            writer.newLine();
            writer.close();
            return true;
        } catch (IOException e) {
            System.out.println("Could not save question.");
            return false;
        }
    }

    public boolean saveDescriptiveQuestion(String question) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
            writer.write("DESC|" + question);
            writer.newLine();
            writer.close();
            return true;
        } catch (IOException e) {
            System.out.println("Could not save question.");
            return false;
        }
    }
}
