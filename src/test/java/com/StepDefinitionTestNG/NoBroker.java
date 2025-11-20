package com.StepDefinitionTestNG;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import com.base.DriverManager;
import com.context.TestContext;
import io.cucumber.java.en.*;
import utils.ExcelReader;

public class NoBroker {

    String filePath = "src/test/resources/Exceldata/SearchData.xlsx";

    @Given("Open the browser and launch the NoBroker application")
    public void open_the_browser_and_launch_the_no_broker_application() {
        DriverManager.getDriver().get("https://www.nobroker.in/");
    }

    @When("User selects city and enters location from Excel row {int}")
    public void user_selects_city_and_enters_location_from_excel_row(Integer rowNum) throws InvalidFormatException {
        String city = ExcelReader.getCellData(filePath, "LocationSearch", rowNum, 0);
        String location = ExcelReader.getCellData(filePath, "LocationSearch", rowNum, 1);

        TestContext.home.selectCity(city);
        TestContext.home.enterLocation(location);
    }

    @Then("User should see location suggestions")
    public void user_should_see_location_suggestions() {
        TestContext.home.printSuggestions();
    }

    @Then("User selects the second suggestion from the dropdown")
    public void user_selects_the_second_suggestion_from_the_dropdown() {
        TestContext.home.selectSecondSuggestion();
    }

    @Given("User clicks on the search button")
    public void user_clicks_on_the_search_button() {
        TestContext.home.clickSearchButton();
    }

    @Then("Property listings should be displayed")
    public void property_listings_should_be_displayed() {
        System.out.println("Search executed. Property listings should be visible.");
    }

    @Given("Close the browser and end the session")
    public void close_the_browser_and_end_the_session() {
        DriverManager.quitDriver();
    }
}