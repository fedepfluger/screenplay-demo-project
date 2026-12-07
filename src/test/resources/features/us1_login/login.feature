@Epic:1-AccessManagement @US:1_Login
Feature: US1_Login

  @TC:1 @smoke
  Scenario: US1_Login - Successful login
    Given the user has the ability to log in as "standard"
    And the user is on the "login" page
    When the user logs in with their credentials
    Then the user reaches the products page titled "Products"

  @TC:2
  Scenario: US1_Login - Login with incomplete data
    Given the user has the ability to log in as "standard"
    And the user is on the "login" page
    When the user submits the login form with only the "username"
    Then the user sees the login error "Epic sadface: Password is required"
    When the user returns to the "login" page
    And the user submits the login form with only the "password"
    Then the user sees the login error "Epic sadface: Username is required"

  @TC:3
  Scenario: US1_Login - Login with invalid data
    Given the user has the ability to log in as "invalid"
    And the user is on the "login" page
    When the user logs in with their credentials
    Then the user sees the login error "Epic sadface: Username and password do not match any user in this service"

  @TC:4
  Scenario: US1_Login - Login with a locked out account
    Given the user has the ability to log in as "locked"
    And the user is on the "login" page
    When the user logs in with their credentials
    Then the user sees the login error "Epic sadface: Sorry, this user has been locked out."
