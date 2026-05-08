Feature: Manage dishes in a restaurant
  As a restaurant owner,
  I want to manage the dishes on my menu,
  So that I can add, update, or remove them when needed.

  Background:
    Given a restaurant named "Mcdo" with address "1 rue de vie", establishment type of "RESTAURANT", and a cooking type of "AMERICAN" and the owner is "ORDER"


  # --- Add dish ---
  Scenario: Successfully add a valid dish
    When I add a dish named "Spaghetti Carbonara" with a price of 5 € and a type of "MAINCOURSE" and a sub type of "PASTA"
    Then the dish is added to the menu

  Scenario: Add a dish with invalid price
    When I try to add a dish named "Tuna Salad" with a negative price of -5 €
    Then the system shows an error message
    And the dish is not added to the menu

  # --- Edit dish ---
  Scenario: Successfully update the name and price of a dish
    Given my menu contains a dish named "Margherita Pizza" priced at 10 €
    When I update the name to "Margherita Deluxe"
    And I change the price to 11 €
    Then the dish name is "Margherita Deluxe" and price is 11 €

  Scenario: Fail to update dish with invalid price
    Given my menu contains a dish named "Margherita Pizza" priced at 10 €
    When I change the price to a negative price of -11 €
    Then the system shows an error message

  # --- Remove dish ---
  Scenario: Successfully remove a dish
    And my menu contains a dish named "Beef Bourguignon" priced at 10 €
    When I remove the dish
    Then the dish is no longer present in the menu

