@NoBroker
Feature: NoBroker Property Search Automation

  ###################################################
  # 1. Open Browser and Launch NoBroker Application
  ###################################################
  @OpenBrowser
  Scenario: Launch Chrome browser and open NoBroker website
    Given Open the browser and launch the NoBroker application

  ###################################################
  # 2. Select City and Search Location from Excel
  ###################################################
  @CitySearch
  Scenario: Select city and search location using Excel data
    When User selects city and enters location from Excel row 1
    Then User should see location suggestions
    And User selects the second suggestion from the dropdown

  ###################################################
  # 3. Click on Search Button
  ###################################################
  @SearchClick
  Scenario: Click on search button to view property listings
    Given User clicks on the search button
    Then Property listings should be displayed

  ###################################################
  # 4. Close Browser
  ###################################################
  @CloseBrowser
  Scenario: Close the browser after test execution
    Given Close the browser and end the session