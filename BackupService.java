package backup;

//import auth.SessionDAO;
import auth.SessionDAO.SessionData;

public class BackupService {
    private BackupDAO backupDAO;
    private FileBackupManager fileBackupManager;

    public BackupService(BackupDAO backupDAO, FileBackupManager fileBackupManager) {
        this.backupDAO = backupDAO;
        this.fileBackupManager = fileBackupManager;
    }
    
    public synchronized void saveBackup(SessionData data) {
        backupDAO.saveBackup(data);
        fileBackupManager.writeBackupCopy(data);
    }

    public synchronized SessionData loadBackup() {
        return backupDAO.loadBackup();
    }

    public synchronized boolean hasBackup() {
        return backupDAO.hasBackup();
    }

    public synchronized void clearBackup() {
        backupDAO.clearBackup();
        fileBackupManager.clearBackupCopy();
    }
}
