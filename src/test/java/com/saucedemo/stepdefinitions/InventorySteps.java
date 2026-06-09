package com.saucedemo.stepdefinitions;

import com.saucedemo.base.DriverFactory;
import com.saucedemo.pages.HomePage;
import com.saucedemo.utilities.ExtentReportManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventorySteps {
    private final HomePage homePage = new HomePage(DriverFactory.getDriver());

    @Then("User should see that products grid contains item {string}")
    public void userShouldSeeThatProductsGridContainsItem(String expectedItemName) {
        List<String> productNames = homePage.getProductNames();
        Assert.assertTrue(productNames.contains(expectedItemName), 
                "Product '" + expectedItemName + "' not found in inventory list!");
        ExtentReportManager.logPass("Verified that products grid contains: " + expectedItemName);
    }

    @When("User selects product sort option {string}")
    public void userSelectsProductSortOption(String sortOption) {
        homePage.selectSortOption(sortOption);
        ExtentReportManager.logInfo("Selected sorting option: " + sortOption);
    }

    @Then("Products list should be sorted correctly by {string}")
    public void productsListShouldBeSortedCorrectlyBy(String criteria) {
        switch (criteria.toLowerCase().trim()) {
            case "alphabetical_asc" -> {
                List<String> actualNames = homePage.getProductNames();
                List<String> expectedSortedNames = new ArrayList<>(actualNames);
                Collections.sort(expectedSortedNames);
                Assert.assertEquals(actualNames, expectedSortedNames, "Alphabetical ASC sorting failed!");
                ExtentReportManager.logPass("Successfully verified Alphabetical ASC sorting.");
            }
            case "alphabetical_desc" -> {
                List<String> actualNames = homePage.getProductNames();
                List<String> expectedSortedNames = new ArrayList<>(actualNames);
                expectedSortedNames.sort(Collections.reverseOrder());
                Assert.assertEquals(actualNames, expectedSortedNames, "Alphabetical DESC sorting failed!");
                ExtentReportManager.logPass("Successfully verified Alphabetical DESC sorting.");
            }
            case "price_asc" -> {
                List<Double> actualPrices = homePage.getProductPrices();
                List<Double> expectedSortedPrices = new ArrayList<>(actualPrices);
                Collections.sort(expectedSortedPrices);
                Assert.assertEquals(actualPrices, expectedSortedPrices, "Price ASC sorting failed!");
                ExtentReportManager.logPass("Successfully verified Price ASC sorting.");
            }
            case "price_desc" -> {
                List<Double> actualPrices = homePage.getProductPrices();
                List<Double> expectedSortedPrices = new ArrayList<>(actualPrices);
                expectedSortedPrices.sort(Collections.reverseOrder());
                Assert.assertEquals(actualPrices, expectedSortedPrices, "Price DESC sorting failed!");
                ExtentReportManager.logPass("Successfully verified Price DESC sorting.");
            }
            default -> throw new IllegalArgumentException("Unknown sorting criteria: " + criteria);
        }
    }
}
