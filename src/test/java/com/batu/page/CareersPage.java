package com.batu.page;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.batu.base.BasePage;


/**
 * Depending on the size of the Careers Page, it would be best to
 * divide each page either by department or functionality
 * I am putting everything in the Careers Page for now
 * 
 */
public class CareersPage extends BasePage {
    public CareersPage(WebDriver driver){
        super(driver);
    }

    //========= Locators =========
    public static final By COOKIE_BANNER_TITLE = By.id("wt-cli-cookie-banner-title");
    public static final By SEE_ALL_QA_JOBS_BUTTON = By.xpath("//a[@href='https://insiderone.com/careers/open-positions/?department=qualityassurance']");
    public static final By NO_JOB_RESULTS_CONTAINER = By.xpath("//*[contains(@class, 'no-job-result')]");
    public static final By POSITION_LIST_ITEM = By.xpath("//*[contains(@class, 'position-list-item-wrapper')]");
    public static final By POSITION_LIST_ITEM_TITLE = By.xpath("//*[contains(@class, 'position-title')]");
    public static final By POSITION_LIST_ITEM_DEPARTMENT = By.xpath("//*[contains(@class, 'position-department')]");
    //============================

    public CareersPage navigateToQaCareers(){
        driver.get("https://insiderone.com/careers/quality-assurance/");
        return this;
    }

    /* Another naming could be "navigateToQaJobs"
     */
    public CareersPage clickSeeAllQaJobs(){
        clickElement(SEE_ALL_QA_JOBS_BUTTON);
        return this;
    }

    public CareersPage verifyPageLoad() {
        waitPageLoadComplete();
        return this;
    }

    public CareersPage verifyJobListPolling() {
        waitElementDisappear(NO_JOB_RESULTS_CONTAINER, 15);
        return this;
    }

    public CareersPage verifyJobListContent() {
        List<WebElement> positionList = getElements(POSITION_LIST_ITEM);
        List<WebElement> positionTitleList = getElements(POSITION_LIST_ITEM_TITLE);
        List<WebElement> positionDepartmentList = getElements(POSITION_LIST_ITEM_DEPARTMENT);

        int positionCount = positionList.size();
        for (int i = 0; i < positionCount; i++) {
            String title = positionTitleList.get(i).getText();System.out.println("title: "+ title);
            String department = positionDepartmentList.get(i).getText();System.out.println("department: "+ department);

            Assertions.assertTrue(title.contains("Quality Assurance"));
            Assertions.assertTrue(department.equals("Quality Assurance"));
            System.out.println(i + " done\n");
        }
        return this;
    }

}
