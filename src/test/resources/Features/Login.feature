Feature: Login functionality


  @Regression
  Scenario: Login with valid credentials
    Given user is on login page
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should be redirected to the products page







 Scenario Outline: Login with invalid credentials
    Given user is on login page
    When user logs in with username "<username>" and password "<password>"


  Examples:
      | username     | password    | errorMessage                                           |
      | invalid_user | wrong_pass  | Epic sadface: Username and password do not match any user in this service |
     |                 | secret_sauce | Epic sadface: Username is required                                        |
      | standard_user   |              | Epic sadface: Password is required                                        |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |

