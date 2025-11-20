package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/Features",          
    glue = {"com.StepDefinitionTestNG"}, 
    plugin = {
        "pretty",                                      
        "html:target/cucumber-reports/Cucumber.html",  
        "json:target/cucumber-reports/Cucumber.json",  
        "junit:target/cucumber-reports/Cucumber.xml",  
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },
    monochrome = true,                                 
    tags = "@NoBroker"                               
)
public class TestRunnerTestNG extends AbstractTestNGCucumberTests {
}