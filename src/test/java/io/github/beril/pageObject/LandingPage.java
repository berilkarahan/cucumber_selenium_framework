package io.github.beril.pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class LandingPage {

    public WebDriver driver;//LandingPage StepDefde bu classın oblesini oluştururken driver i constructor a parametre veröiştik
    //burada da global bir variable oluşturuyoruz ki bu classın her yerinde erişilebildin constructor a parametre gelen driver

    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    By search = By.xpath("//input[@type='search']");
    By productName = By.cssSelector("h4.product-name");
    By topDeals = By.linkText("Top Deals");
    By increment = By.xpath("//a[text()='+']");
    By addToCard = By.xpath("//button[text()='ADD TO CART']");

    public void searchItem(String productShortName) {
        driver.findElement(search).sendKeys(productShortName + Keys.ENTER);
    }

    public void getSearchText() {
        driver.findElement(search).getText();
    }

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    public void clickTopDeals(){
        driver.findElement(topDeals).click();
    }

    public String getTitleLandingPage(){
        return driver.getTitle();
    }

    public void incrementProduct(int quantity) {
        int i = quantity - 1;
        while (i > 0) {
            driver.findElement(increment).click();
            i--;
        }


    }

    public void addToCard() {
        driver.findElement(addToCard).click();
    }

}
