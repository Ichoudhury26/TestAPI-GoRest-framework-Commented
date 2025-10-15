package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import auth.TokenManager;
import config.ConfigManager;
import static io.restassured.RestAssured.given;
import java.util.Map;

/**
 * APIUtils contains reusable methods to send REST API requests.
 * It automatically injects the Bearer token and sets the baseURI.
 */
public class APIUtils {
    static {
        // Load baseURI once
        RestAssured.baseURI = ConfigManager.getProperty("baseURI");
    }

    public static Response get(String path) {
        return given()
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .when()
                .get(path);
    }

    public static Response post(String path, Map<String, Object> body) {
        return given()
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .contentType("application/json")
                .body(body)
                .when()
                .post(path);
    }

    public static Response put(String path, Map<String, Object> body) {
        return given()
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .contentType("application/json")
                .body(body)
                .when()
                .put(path);
    }

    public static Response delete(String path) {
        return given()
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .when()
                .delete(path);
    }
}
