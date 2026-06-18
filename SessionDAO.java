package auth;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class SessionDAO {
    private static final String FILE_NAME = "session.txt";

    // This inner class stores only important session data
    public static class SessionData {
        private String username;
        private ArrayList<String> answers;
        private int currentQuestionIndex;
        private int remainingTime;

        public SessionData() {
            answers = new ArrayList<String>();
        }

        public synchronized String getUsername() {
            return username;
        }

        public synchronized void setUsername(String username) {
            this.username = username;
        }

        public synchronized ArrayList<String> getAnswers() {
            return answers;
        }

        public synchronized int getCurrentQuestionIndex() {
            return currentQuestionIndex;
        }

        public synchronized void setCurrentQuestionIndex(int currentQuestionIndex) {
            this.currentQuestionIndex = currentQuestionIndex;
        }

        public synchronized int getRemainingTime() {
            return remainingTime;
        }

        public synchronized void setRemainingTime(int remainingTime) {
            this.remainingTime = remainingTime;
        }

        public synchronized String getAnswerAt(int index) {
            if (index >= 0 && index < answers.size()) {
                return answers.get(index);
            }
            return "";
        }

        public synchronized void setAnswerAt(int index, String answer) {
            if (index >= 0 && index < answers.size()) {
                answers.set(index, answer);
            }
        }
    }

    public synchronized void saveSession(SessionData data) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            writer.write("username=" + safeValue(data.getUsername()) + "\n");
            writer.write("index=" + data.getCurrentQuestionIndex() + "\n");
            writer.write("time=" + data.getRemainingTime() + "\n");

            ArrayList<String> answers = data.getAnswers();
            for (int i = 0; i < answers.size(); i++) {
                writer.write("answer" + i + "=" + safeValue(answers.get(i)) + "\n");
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save session data.");
        }
    }

    public synchronized SessionData loadSession() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }

        SessionData data = new SessionData();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = reader.readLine()) != null) {
                int position = line.indexOf('=');
                if (position == -1) {
                    continue;
                }

                String key = line.substring(0, position);
                String value = line.substring(position + 1);

                if (key.equals("username")) {
                    data.setUsername(value);
                } else if (key.equals("index")) {
                    data.setCurrentQuestionIndex(Integer.parseInt(value));
                } else if (key.equals("time")) {
                    data.setRemainingTime(Integer.parseInt(value));
                } else if (key.startsWith("answer")) {
                    data.getAnswers().add(value);
                }
            }

            reader.close();
            return data;
        } catch (Exception e) {
            System.out.println("Could not load session data.");
            return null;
        }
    }

    public synchronized boolean hasSession() {
        File file = new File(FILE_NAME);
        return file.exists() && file.length() > 0;
    }

    public synchronized void clearSession() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            writer.write("");
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not clear session file.");
        }
    }

    private String safeValue(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\n", " ").replace("\r", " ");
    }
}
