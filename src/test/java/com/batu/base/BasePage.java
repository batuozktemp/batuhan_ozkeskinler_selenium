package com.batu.base;
import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage{
    protected WebDriver driver;
    static JavascriptExecutor jsDriver = null;
    
    public BasePage(WebDriver driver){
        this.driver = driver;
    }

    //========= Locators =========
    /* In case of multiple type of locators (ex. iOS & Android) it is best to
     * have a PageFactory | LocatorHelper so that each different DOM type element
     * can have the same variable name but different definitions. This can help isolate
     * the elements from the page structure itself. */

    public static final By SITE_HEADER = By.className("header-wrapper");
    public static final By SITE_HEADER_XPATH = By.xpath("//div[@class='header-wrapper']");
    //============================

    public void waitPageLoadComplete() {
		jsDriver = (JavascriptExecutor)driver;
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			public Boolean apply(WebDriver driver) {
				return jsDriver.executeScript("return document.readyState", true).toString().equals("complete");
			}
		};
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); //Duration should be stored in the properties for ease of access
            // System.out.println("Started waiting");
            // long startedTime = System.currentTimeMillis();
			wait.until(expectation);
            // System.out.println("Elapsed: " + (System.currentTimeMillis() - startedTime));
		} catch (Throwable error) {
			Assertions.fail("Page did not load in given time");
		}
	}

    public WebElement getElement(By by){
        return getElement(by, 5);
    }

    public WebElement getElement(By by, int seconds){
        try {
            WebElement element;
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
            element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            return element;
        } catch (Exception e) {
            Assertions.fail("Could not find element:" +"\n" + e.toString());
			return null;
        }
    }

    public List<WebElement> getElements(By by){
        return driver.findElements(by);
    }

    public boolean isElementPresent(By by) {
		return isElementPresent(by, 1);
	}

    public boolean isElementPresent(By by, int seconds) {
		try {
			getElement(by, seconds);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

    public void waitElementDisappear(By by, int maxWait) {
        for(int counter = 0; counter < maxWait; counter++){
			try {
				long startedTime = System.currentTimeMillis();
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxWait));
                wait.until(ExpectedConditions.presenceOfElementLocated(by));
				Thread.sleep(1000 - (System.currentTimeMillis() - startedTime));
			} catch (Exception e) {
				break;
			}
            
            if((counter+1)==maxWait)
                Assertions.fail("Element did not disappear:");
		}
	}

    public WebElement clickElement(By by) {
		WebElement element = getElement(by);
		// String elementTagName = element.getTagName();
		element.click();
//		logger.info("Element click: " + elementTagName);
		return element;
	} 
}