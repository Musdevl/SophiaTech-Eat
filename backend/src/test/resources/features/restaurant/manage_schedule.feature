Feature: Manage schedules in a restaurant
  As a restaurant owner,
  I want to manage the schedule of my restaurant planning,
  So that I can add, update, or remove them when needed.

  Background:
    Given a restaurant named "Mcdo" with address "2 rue de vie", establishment type of "RESTAURANT" and a cooking type of "AMERICAN" and the owner is "DORIAN" for managing schedule

    # --- Add Schedule ---
  Scenario: Successfully add a valid schedule
    When I create my "MONDAY" schedule with an opening hour of 12:00 and a closing hour of 14:30 with a capacity of 5
    Then the schedule have now 5 time slots

  Scenario: Adding a schedule with an invalid time failed
    When I create my "MONDAY" schedule with an opening hour of 12:00 and a closing hour of 14:45 with a capacity of 5
    Then my restaurant schedule is empty
    And an exception is raised

  Scenario: Adding a schedule that overlaps with another schedule
    And I create my "MONDAY" schedule with an opening hour of 12:00 and a closing hour of 14:00 with a capacity of 5
    When I create my "MONDAY" schedule with an opening hour of 13:00 and a closing hour of 14:30 with a capacity of 5
    Then the schedule have now 4 time slots
    And an exception is raised

    # --- Edit Schedule ---

  Scenario: Successfully edit the capacity a of schedule
    And I create my "MONDAY" schedule with an opening hour of 12:00 and a closing hour of 14:30 with a capacity of 5
    When I edit the capacity of the first time slot to 6
    Then the capacity of my first time slot is 6

  Scenario: Editing a schedule capacity with an invalid capacity failed
    When I create my "MONDAY" schedule with an opening hour of 12:00 and a closing hour of 14:30 with a capacity of 5
    And I edit the capacity of the first time slot to -1
    Then the capacity of my first time slot is 5

    # --- Remove Schedule ---

  Scenario: Successfully remove a schedule
    And I create my "MONDAY" schedule with an opening hour of 12:00 and a closing hour of 14:30 with a capacity of 5
    When I remove the first schedule
    Then the schedule have now 4 time slots