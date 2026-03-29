package io.github.beril.utils;

import io.github.beril.pageObject.PageObjectManager;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class TestContextSetup {
    public WebDriver driver;
    public String landingPageProductName;
    public PageObjectManager pageObjectManager;
    public TestBase testBase;
    public GenericUtils genericUtils;

    public TestContextSetup() throws IOException {//constructor

        testBase = new TestBase();

        driver = testBase.WebDriverManager(); //  SADECE 1 KEZ

        pageObjectManager = new PageObjectManager(driver); //  aynısını kullan
        genericUtils = new GenericUtils(driver);           //  aynısını kullan

    }


}
