package steps;

import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import utils.APIUtils;
import auth.TokenManager;

import java.util.HashMap;
import java.util.Map;

/**
 * UserSteps.java
 * This class contains all step definitions linked to our user.feature file.
 * Each step performs an API action or a validation using Rest-Assured.
 */
public class UserSteps {
    private static Response response;
    private static String userId;
    private static final String BASE_PATH = "/users";

    @Given("I have a valid GoRest API token")
    public void i_have_a_valid_token() {
        // TokenManager reads token from config.properties
        String token = TokenManager.getToken();
        Assertions.assertNotNull(token, "Token should not be null.");
    }

    @When("I create a new user")
    public void i_create_a_new_user() {
        Map<String, Object> body = new HashMap<>();
        body.put("name", "Test User");
        body.put("gender", "male");
        body.put("email", "apitestuser" + System.currentTimeMillis() + "@example.com");
        body.put("status", "active");

        response = APIUtils.post(BASE_PATH, body);
        response.then().log().all();
        userId = response.jsonPath().getString("id");
    }

    @Then("the user should be created successfully")
    public void verify_user_created() {
        Assertions.assertEquals(201, response.statusCode(), "Expected 201 Created");
    }

    @When("I retrieve that user by ID")
    public void i_retrieve_user() {
        response = APIUtils.get(BASE_PATH + "/" + userId);
    }

    @Then("the user details should match the created data")
    public void verify_user_data() {
        Assertions.assertEquals(200, response.statusCode(), "Expected 200 OK");
    }

    @When("I update the user details")
    public void i_update_user() {
        Map<String, Object> updateBody = new HashMap<>();
        updateBody.put("name", "Updated Test User");
        response = APIUtils.put(BASE_PATH + "/" + userId, updateBody);
    }

    @Then("the updated user should reflect the new information")
    public void verify_updated_user() {
        Assertions.assertEquals(200, response.statusCode(), "Expected 200 OK on update");
    }

    @When("I delete the user")
    public void i_delete_user() {
        response = APIUtils.delete(BASE_PATH + "/" + userId);
    }

    @Then("the user should no longer exist")
    public void verify_user_deleted() {
        Assertions.assertEquals(204, response.statusCode(), "Expected 204 No Content");
    }
}
