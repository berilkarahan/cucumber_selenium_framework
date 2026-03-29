package io.github.beril.step_definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.beril.pageObject.LandingPage;
import io.github.beril.pageObject.OffersPage;
import io.github.beril.pageObject.PageObjectManager;
import io.github.beril.utils.TestContextSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class OfferPageStepDefinitions {
    public WebDriver driver;
    public String landingPageProductName;
    public String offerPageProductName;
    TestContextSetup testContextSetup;
    PageObjectManager pageObjectManager;

    public OfferPageStepDefinitions(TestContextSetup testContextSetup) {

        this.testContextSetup = testContextSetup;
        this.pageObjectManager = testContextSetup.pageObjectManager;
    }

    @Then("^User searched for (.+)  shortname in offers page$")
    public void user_searched_for_same_shortname_in_offers_page(String productShortName) throws InterruptedException {

        switchToOfferPage();

        Thread.sleep(5000);

        OffersPage offersPage = pageObjectManager.getOffersPage();
        

        offersPage.searchItem(productShortName);

        offerPageProductName = offersPage.getProductName();

    }


    public void switchToOfferPage() {

        if (testContextSetup.driver.getCurrentUrl().equals("https://rahulshettyacademy.com/seleniumPractise/#/offers")) {
            return;
        }


        // pageObjectManager = new PageObjectManager(testContextSetup.driver);

        LandingPage landingPage = testContextSetup.pageObjectManager.getLandingPage();
        landingPage.clickTopDeals();
        testContextSetup.genericUtils.SwitchWindowToChild();


    }

    @Then("validate product name in offers page matches with landing page")
    public void validate_product_name_in_offers_page_matches_with_landing_page() {
        Assert.assertEquals(testContextSetup.landingPageProductName, offerPageProductName);
    }

}
