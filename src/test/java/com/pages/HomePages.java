package com.pages;

import com.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePages extends BasePage {

    @FindBy(xpath = "//div[@id='searchCity']")
    private WebElement cityDropdown;

    @FindBy(xpath = "/html/body/div[3]/div/div/div[2]/div[4]/div[2]/div/div/input")
    private WebElement locationInput;

    @FindBy(xpath = "/html/body/div[3]/div/div/div[2]/div[4]/button")
    private WebElement searchButton;

    public void selectCity(String cityName) {
        click(cityDropdown);
        WebElement cityOption = driver.findElement(By.xpath("//div[text()='" + cityName + "']"));
        cityOption.click();
    }

    public void enterLocation(String location) {
        type(locationInput, location);
    }

    public void printSuggestions() {
        List<WebElement> suggestions = driver.findElements(By.xpath("//div[@class='autocomplete-dropdown-container']/div"));
        System.out.println("Total suggestions found: " + suggestions.size());
        for (int i = 0; i < suggestions.size(); i++) {
            System.out.println("Suggestion " + (i + 1) + ": " + suggestions.get(i).getText());
        }
    }

    public void selectSecondSuggestion() {
        try {
            List<WebElement> suggestions = driver.findElements(By.xpath("//div[@class='autocomplete-dropdown-container']/div"));
            if (suggestions.size() >= 2) {
                suggestions.get(1).click(); 
            } else {
                System.out.println("Less than 2 suggestions found. Cannot select second.");
            }
        } catch (Exception e) {
            System.out.println("Error selecting second suggestion: " + e.getMessage());
        }
    }

    public void clickSearchButton() {
        click(searchButton);
    }
}