package com.batu.test;
import com.batu.base.BaseTest;
import com.batu.page.CareersPage;
import com.batu.page.LandingPage;
import org.junit.jupiter.api.Test;

public class CareerPageSearchTests extends BaseTest{
    @Test
    public void jobApplicationSearchTest() throws InterruptedException{
        new LandingPage(driver)
        .verifyPageLoad();

        new CareersPage(driver)
        .navigateToQaCareers()
        .clickSeeAllQaJobs()
        .verifyJobListPolling()
        .verifyJobListContent();
    }
}
