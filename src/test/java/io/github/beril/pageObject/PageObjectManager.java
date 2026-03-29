package io.github.beril.pageObject;

import io.github.beril.utils.GenericUtils;
import org.openqa.selenium.WebDriver;

public class PageObjectManager {
    public LandingPage landingPage;
    public WebDriver driver;
    public OffersPage offersPage;
    public CheckoutPage checkoutPage;

    public PageObjectManager(WebDriver driver) {//constructor ->bu classdan obje oluşturulduğunda çağırılır
        this.driver = driver;//consructor a driver parametresi verilir ve bu classdaki driver fieldine constructor a verilen değer atanır
    }


    public LandingPage getLandingPage() {

        landingPage = new LandingPage(driver);
        return landingPage;
    }


    public OffersPage getOffersPage() {
        offersPage = new OffersPage(driver);
        return offersPage;
    }

    public CheckoutPage getCheckoutPage() {
        checkoutPage=new CheckoutPage(driver);
        return checkoutPage;
    }


}
