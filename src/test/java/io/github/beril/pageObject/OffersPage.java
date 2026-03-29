package io.github.beril.pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class OffersPage {
    WebDriver driver;

    public OffersPage(WebDriver driver) {
        this.driver = driver;
    }

    By search = By.xpath("//input[@type='search']");
    By productName = By.cssSelector("tr td:nth-child(1)");


    public void searchItem(String productShortName) {
        driver.findElement(search).sendKeys(productShortName + Keys.ENTER);
    }

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

}
