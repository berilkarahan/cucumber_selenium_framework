package io.github.beril.step_definitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.beril.pageObject.LandingPage;
import io.github.beril.utils.TestContextSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class LandingPageStepDefinitions {
    public WebDriver driver;
    public String landingPageProductName;
    public String offerPageProductName;
    TestContextSetup testContextSetup;
    public LandingPage landingPage;

    public LandingPageStepDefinitions(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
        this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
    }

    @Given("User is on GreenCard Landing page")
    public void user_is_on_green_card_landing_page() {
        /*
        testContextSetup.driver = new ChromeDriver();
        testContextSetup.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       testContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

         */


        Assert.assertTrue(landingPage.getTitleLandingPage().contains("GreenKart"));
    }

    @When("^User searched with shortname (.+) and extracted actual name of product$")
    public void user_searched_with_shortname_and_extracted_actual_name_of_product(String productShortName) throws InterruptedException {


        landingPage.searchItem(productShortName);

        Thread.sleep(3000);
        String resultText = landingPage.getProductName();
        String[] stringArray = resultText.split("-");

        testContextSetup.landingPageProductName = stringArray[0].trim();

        System.out.println(testContextSetup.landingPageProductName + " is extracted from the home page");


    }

    @When("Added {string} items of the selected product to card")
    public void added_items_of_the_selected_product_to_card(String quantity) {

        landingPage.incrementProduct(Integer.parseInt(quantity));
        landingPage.addToCard();

    }


}
