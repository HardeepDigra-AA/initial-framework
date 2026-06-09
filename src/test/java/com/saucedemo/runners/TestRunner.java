package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(features = { "src/test/resources/features" }, glue = { "com.saucedemo.stepdefinitions" }, plugin = {
        "pretty",
        "html:target/cucumber-reports/cucumber-pretty.html",
        "json:target/cucumber-reports/CucumberTestReport.json",
        "rerun:target/cucumber-reports/rerun.txt"
}, 
// tags = "@testing", 
monochrome = true, dryRun = false)
public class TestRunner extends AbstractTestNGCucumberTests {

    /**
     * Overrides the scenarios method to enable parallel execution using TestNG
     * DataProvider
     */
    @Override
    @DataProvider(parallel = false) // Set to true to execute scenarios in parallel
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
