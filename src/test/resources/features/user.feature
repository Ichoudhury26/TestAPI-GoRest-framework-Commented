Feature: GoRest User API Testing
  This feature tests the CRUD (Create, Read, Update, Delete) operations using GoRest public API.

  Scenario: Full user lifecycle
    Given I have a valid GoRest API token
    When I create a new user
    Then the user should be created successfully
    When I retrieve that user by ID
    Then the user details should match the created data
    When I update the user details
    Then the updated user should reflect the new information
    When I delete the user
    Then the user should no longer exist
