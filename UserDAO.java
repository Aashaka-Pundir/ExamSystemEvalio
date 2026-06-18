package auth;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class UserDAO {
    private static final String FILE_NAME = "users.txt";

    public boolean saveUser(String username, String password, String role) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
            writer.write(username + "," + password + "," + role);
            writer.newLine();
            writer.close();
            return true;
        } catch (IOException e) {
            System.out.println("Could not save user.");
            return false;
        }
    }

    public boolean userExists(String username) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return false;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2 && parts[0].equals(username)) {
                    reader.close();
                    return true;
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Could not read users file.");
        }

        return false;
    }

    public String checkLogin(String username, String password) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    if (parts[0].equals(username) && parts[1].equals(password)) {
                        reader.close();
                        return parts[2];
                    }
                }
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Could not verify login.");
        }

        return null;
    }
}
