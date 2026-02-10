Feature: Calculator Operations
  As a user
  I want to perform basic arithmetic operations
  So that I can calculate results quickly

  Scenario: Add two numbers
    Given I have a calculator
    When I add 5 and 3
    Then the result should be 8

  Scenario: Subtract two numbers
    Given I have a calculator
    When I subtract 3 from 10
    Then the result should be 7

  Scenario Outline: Multiply numbers
    Given I have a calculator
    When I multiply <num1> and <num2>
    Then the result should be <result>

    Examples:
      | num1 | num2 | result |
      | 2    | 3    | 6      |
      | 5    | 4    | 20     |
      | 7    | 0    | 0      |