Feature: Saucedemo Login and Cart


  Scenario: Login, add product, go to cart, and checkout
    Given user is on login page
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should be redirected to the products page
    And user adds product to cart
    And user goes to cart