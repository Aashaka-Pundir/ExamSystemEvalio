package backup;
import auth.SessionDAO;
import auth.SessionDAO.SessionData;
public class AutoSaveScheduler extends Thread {
    private SessionData sessionData;
    private SessionDAO sessionDAO;
    private BackupService backupService;
    private boolean running;
    private int saveCounter;
    public AutoSaveScheduler(SessionData sessionData, SessionDAO sessionDAO, BackupService backupService) {
        this.sessionData = sessionData;
        this.sessionDAO = sessionDAO;
        this.backupService = backupService;
        this.running = true;
        this.saveCounter = 0;
    }
    
    public void run() {
        while (running) {
            try {
                Thread.sleep(1000); // timer decreases every 1 second
                synchronized (sessionData) {
                    // Simple timer fix:
                    // decrease only the saved integer timeLeft every second
                    if (sessionData.getRemainingTime() > 0) {
                        sessionData.setRemainingTime(sessionData.getRemainingTime() - 1);
                    }
                    saveCounter++;
                    // Save backup after every 5 seconds
                    if (saveCounter >= 5) {
                        sessionDAO.saveSession(sessionData);
                        backupService.saveBackup(sessionData);
                        saveCounter = 0;
                        System.out.println("[AutoSave] Progress saved in background.");
                    }
                }
            } catch (InterruptedException e) {
                running = false;
            } catch (Exception e) {
                System.out.println("[AutoSave] Error while saving.");
            }
        }
    }
    public void stopScheduler() {
        running = false;
        interrupt();
    }
}
