package auth;

import config.ConfigManager;

/**
 * TokenManager reads the token from config.properties file.
 */
public class TokenManager {
    public static String getToken() {
        return ConfigManager.getProperty("token");
    }
}
