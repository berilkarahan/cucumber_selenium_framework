package io.github.beril.step_definitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.beril.pageObject.CheckoutPage;
import io.github.beril.utils.TestContextSetup;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CheckOutStepDefinitions {


    public WebDriver driver;
    public TestContextSetup testContextSetup;
    public CheckoutPage checkoutPage;


    public CheckOutStepDefinitions(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
       this.checkoutPage =  testContextSetup.pageObjectManager.getCheckoutPage();
    }


    @Then("^User proceeds  to Checkout and validate the (.+) items in checkout page$")
    public void user_proceeds_to_checkout_and_validate_the_tom_items_in_checkout_page(String itemName) throws InterruptedException {



        checkoutPage.CheckoutItems();

        System.out.println(checkoutPage.productName() + " is extracted from the checkout page");



    }
    @Then("verify user has ability to enter promo code and place the order")
    public void verify_user_has_ability_to_enter_promo_code_and_place_the_order() {


        Assert.assertTrue(checkoutPage.verifyPromoBtn());
        Assert.assertTrue(checkoutPage.verifyPlaceOrderBtn());
    }



}
