package backup;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import auth.SessionDAO;
import auth.SessionDAO.SessionData;
public class BackupDAO {
    private static final String FILE_NAME = "backup.txt";
    public synchronized void saveBackup(SessionData data) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            writer.write("username=" + safeValue(data.getUsername()) + "\n");
            writer.write("index=" + data.getCurrentQuestionIndex() + "\n");
            writer.write("time=" + data.getRemainingTime() + "\n");
            for (int i = 0; i < data.getAnswers().size(); i++) {
                writer.write("answer" + i + "=" + safeValue(data.getAnswers().get(i)) + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save backup.");
        }
    }
    public synchronized SessionData loadBackup() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }
        SessionDAO.SessionData data = new SessionDAO.SessionData();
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
        } catch (Exception e) {
            System.out.println("Could not load backup.");
            return null;
        }
        return data;
    }
    public synchronized boolean hasBackup() {
        File file = new File(FILE_NAME);
        return file.exists() && file.length() > 0;
    }
    public synchronized void clearBackup() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            writer.write("");
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not clear backup file.");
        }
    }
    private String safeValue(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\n", " ").replace("\r", " ");
    }
}