package backup;
import java.io.FileWriter;
import java.io.IOException;
import auth.SessionDAO.SessionData;
public class FileBackupManager {
    private static final String COPY_FILE_NAME = "backup_copy.txt";
    public void writeBackupCopy(SessionData data) {
        try {
            FileWriter writer = new FileWriter(COPY_FILE_NAME);
            writer.write("username=" + safeValue(data.getUsername()) + "\n");
            writer.write("index=" + data.getCurrentQuestionIndex() + "\n");
            writer.write("time=" + data.getRemainingTime() + "\n");
            for (int i = 0; i < data.getAnswers().size(); i++) {
                writer.write("answer" + i + "=" + safeValue(data.getAnswers().get(i)) + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not create backup copy file.");
        }
    }
    public void clearBackupCopy() {
        try {
            FileWriter writer = new FileWriter(COPY_FILE_NAME);
            writer.write("");
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not clear backup copy file.");
        }
    }
    private String safeValue(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\n", " ").replace("\r", " ");
    }
}
