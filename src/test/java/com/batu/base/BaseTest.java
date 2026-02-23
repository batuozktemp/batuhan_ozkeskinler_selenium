package com.batu.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Properties;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseTest {
    protected static WebDriver driver;
    static Properties envProperties = new Properties();
    public static String baseUrl;
    DesiredCapabilities capabilities;

    /*This part can be dissected into baforeAll and beforeEach.
     *Assuming once started, all the tests will run with the same configuration,
     *so "driver" definition can be "BeforeAll"
     */
    @BeforeEach
    public void setup() throws Exception{
        try {
            /* Properties can be isolated as an external class/helper if the BaseTest scope
             * is found to be redundant. For the sake of evaluation, I am not going overboard with Utilities
             */
			FileInputStream propertiesStream = new FileInputStream("config/config.properties"); //can be used with json format also
			envProperties.load(new InputStreamReader(propertiesStream, Charset.forName("UTF-8")));
			propertiesStream.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

        String browserName = envProperties.getProperty("browser");
        baseUrl = envProperties.getProperty("baseUrl");

        if (browserName.equals("chrome")) {
            driver = new ChromeDriver();
        } else if (browserName.equals("firefox")) {
            driver = new FirefoxDriver();
        } else {
            throw new RuntimeException("Invalid browser: " + browserName);
        }

        driver.manage().window().maximize();
        driver.get(baseUrl);
    }

    @AfterEach
	public void tearDown() throws Exception{
		driver.quit();
	}
}
