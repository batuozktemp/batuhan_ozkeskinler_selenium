package com.batu.page;

import com.batu.base.BasePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage extends BasePage {
    public LandingPage(WebDriver driver){
        super(driver);
    }

    //========= Locators =========
    public static final By COOKIE_BANNER_TITLE = By.id("wt-cli-cookie-banner-title");
    public static final By REQUEST_A_DEMO_BUTTON = By.xpath("//a[@href='/request-a-demo/']");
    //============================

    public LandingPage verifyPageLoad() {
        waitPageLoadComplete();
        getElement(SITE_HEADER);
        getElement(COOKIE_BANNER_TITLE);
        getElement(REQUEST_A_DEMO_BUTTON);
        return this;
    }
}
