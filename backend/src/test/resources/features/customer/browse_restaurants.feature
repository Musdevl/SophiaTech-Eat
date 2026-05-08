Feature: Browse restaurants
  As a customer,
  I want to filter restaurants based on my preferences,
  So that I can find the best restaurant that fits my needs.

  Background:
    Given a empty filter selection

Scenario: Filter restaurants by availability at a given time
    Given the customer wants to order for 19:00
    When the customer apply the filter
    Then only restaurants able to prepare meals at 19:00 are shown

  Scenario: Filter restaurants by presence of specific dishes
    Given the customer wants "VEGETARIAN" options
    When the customer apply the filter
    Then the customer get restaurants offering "VEGETARIAN" dishes

  Scenario: Filter restaurants by price range
    Given the customer sets the price range between 10 € and 25 €
    When the customer apply the filter
    Then the customer get restaurants that contains dish with prices within 10 € to 25 €

  Scenario: Filter restaurants by cuisine type
    Given the customer selects "ITALIAN" cuisine
    When the customer apply the filter
    Then the customer get restaurants with "ITALIAN" cuisine

  Scenario: Filter restaurants by type of establishment
    Given the customer selects the establishment types "RESTAURANT" and "FOODTRUCK"
    When the customer apply the filter
    Then the customer get restaurant with type "RESTAURANT" and "FOODTRUCK"

  Scenario: Combine multiple filters
    Given the customer wants "VEGETARIAN" options
    And the customer sets the price range between 15 € and 30 €
    When the customer apply the filter
    Then the customer get restaurants offering "VEGETARIAN" dishes
    And the customer get restaurants that contains dish with prices within 15 € to 30 €
