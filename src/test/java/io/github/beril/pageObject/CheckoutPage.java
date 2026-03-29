package io.github.beril.pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    public WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }


    By cartBag = By.xpath("//img[@alt='Cart']");
    By checkoutButton = By.xpath("//button[text()='PROCEED TO CHECKOUT']");
    By promoBtn = By.xpath("//button[text()='Apply']");
    By placeOrderBtn = By.xpath("//button[text()='Place Order']");
    By productName = By.xpath("//p[@class='product-name']");


    public void CheckoutItems() {
        driver.findElement(cartBag).click();
        driver.findElement(checkoutButton).click();
    }

    public Boolean verifyPromoBtn() {
        return driver.findElement(promoBtn).isDisplayed();
    }

    public Boolean verifyPlaceOrderBtn() {
        return driver.findElement(placeOrderBtn).isDisplayed();
    }

    public String productName() {
        String s=driver.findElement(productName).getText();
        String[] stringArr = s.split("-");
        return stringArr[0].trim();


    }



}
