Feature: Google Search on Mobile

  @android @ios
  Scenario: Search for Playwright on mobile browser
    Given I am on the Google home page
    When I search for "Playwright Java"
    Then I should see results related to "Playwright"
