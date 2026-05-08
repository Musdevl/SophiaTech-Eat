Feature: Create order
  As a registered customer,
  I want to finalize my order by confirming the cart, delivery information, and payment,
  So that my order is placed successfully.

  Background:
    Given a restaurant named "LeGourmet" located at "1 rue de Nice" with an establishment type of "RESTAURANT" and a type of "ITALIAN" and the owner is "DORIAN"
    And the restaurant has a dish named "Pizza" with a price of 10, a dish type of "STARTER" and a the sub type of "PIZZA"
    And the restaurant has a schedule for his my "MONDAY" with an opening hour of 12:00 and a closing hour of 14:00 with a capacity of 5
    And customers "John" exists in the database
    And customers "Doe" exists in the database

  Scenario: Customer successfully places an order with card payment
    Given the customer gives the username "John"
    And the customer have the dish named "Pizza" in his cart with a quantity of 1 without toppings
    And the customer gives a delivery location "E310"
    And the customer selects the schedule between 12:00 and 12:30
    And the customer selects "CARD" as payment type
    And the customer gives the "VISA_1234" as payment information
    When the order is placed
    Then the payment status should be "DONE"
    And the order should appear in the customer's order history

  Scenario: Customer successfully places an order with credits
    Given the customer gives the username "Doe"
    And the customer have the dish named "Pizza" in his cart with a quantity of 1 without toppings
    And the customer gives a delivery location "E310"
    And the customer selects the schedule between 12:00 and 12:30
    And the customer have 50 credit on his balance
    And the customer selects "CREDITS" as payment type
    When the order is placed
    Then the payment status should be "DONE"
    And the order should appear in the customer's order history

  Scenario: Customer unsuccessfully places an order with insufficient credits
    Given the customer gives the username "Doe"
    And the customer have the dish named "Pizza" in his cart with a quantity of 1 without toppings
    And the customer gives a delivery location "E310"
    And the customer selects the schedule between 12:00 and 12:30
    And the customer have 1 credit on his balance
    And the customer selects "CREDITS" as payment type
    When the order is placed
    Then the order is refused

  Scenario: Customer successfully places an order without pre-existing account
    Given the customer gives the username "Lila"
    And the customer have the dish named "Pizza" in his cart with a quantity of 1 without toppings
    And the customer gives a delivery location "E310"
    And the customer selects the schedule between 12:00 and 12:30
    And the customer selects "CARD" as payment type
    And the customer gives the "VISA_1234" as payment information
    When the order is placed
    Then the payment status should be "DONE"
    And the order should appear in the customer's order history