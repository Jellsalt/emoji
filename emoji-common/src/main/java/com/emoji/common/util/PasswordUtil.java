package com.emoji.common.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.UUID;

public class PasswordUtil {
    
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    
    public static String generateSalt() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }
    
    public static String encryptPassword(String password, String salt) {
        return encoder.encode(password + salt);
    }
    
    public static boolean matches(String rawPassword, String encryptedPassword, String salt) {
        return encoder.matches(rawPassword + salt, encryptedPassword);
    }
}