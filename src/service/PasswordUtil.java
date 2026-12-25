package service;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    // Convert normal password into a secure hashed password
    public static String hashPassword(String password) {

        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    // Verify entered password against the stored hash
    public static boolean checkPassword(String password, String hashedPassword) {

        return BCrypt.checkpw(password, hashedPassword);
    }
}