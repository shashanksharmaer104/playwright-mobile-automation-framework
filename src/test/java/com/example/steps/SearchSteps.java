package com.example.steps;

import com.example.pages.HomePage;
import com.example.utils.PlaywrightFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public class SearchSteps {
    private static final Logger logger = LogManager.getLogger(SearchSteps.class);
    private HomePage homePage;

    public SearchSteps() {
        this.homePage = new HomePage(PlaywrightFactory.getPage());
    }

    @Given("I am on the Google home page")
    public void i_am_on_the_google_home_page() {
        logger.info("Navigating to Google home page");
        homePage.navigateTo("https://www.google.com");
    }

    @When("I search for {string}")
    public void i_search_for(String query) {
        logger.info("Searching for: " + query);
        homePage.enterSearchQuery(query);
    }

    @Then("I should see results related to {string}")
    public void i_should_see_results_related_to(String expectedText) {
        logger.info("Verifying results contain: " + expectedText);
        String actualText = homePage.getFirstResultText();
        logger.info("Actual first result: " + actualText);
        Assert.assertTrue(actualText.contains(expectedText), 
            "Expected result to contain " + expectedText + " but was " + actualText);
    }
}
