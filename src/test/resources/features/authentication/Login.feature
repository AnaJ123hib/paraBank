Feature: Login
  As a ParaBank user
  I want to authenticate into the application
  So that I can access my banking services

  Background:
    Given the user is on login page

  Scenario: Successful login with valid credentials
    When the user logs in with valid credentials
    Then the account overview page should be displayed

  Scenario: Login without password
    When the user attempts to log in without entering a password
    Then the user should see the message "Please enter a username and password."

  Scenario: Login without username
    When the user attempts to log in without entering a username
    Then the user should see the message "Please enter a username and password."

  Scenario: Login without credentials
    When the user attempts to log in without username and password
    Then the user should see the message "Please enter a username and password."
