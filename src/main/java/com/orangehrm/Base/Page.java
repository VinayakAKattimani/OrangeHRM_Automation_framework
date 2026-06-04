package com.orangehrm.Base;

import com.orangehrm.utilities.ExcelReader;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.TestUtilities;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;
import org.testng.Reporter;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.*;

public class Page {
    public static WebDriver driver;
    public static Wait<WebDriver> wait;
    public static SideBar menu;
    public static Properties OR = new Properties();
    public static Properties config = new Properties();
    public static Properties reportng = new Properties();
    public static FileInputStream fis;
    public static Logger log = Logger.getLogger(Page.class);
    public static Logger appLogs =
            Logger.getLogger("devpinoyLogger");
    public static Select select;
    public static ExtentReports rep = ExtentManager.getInstance();
    public static ExcelReader excel;
    public static ExtentTest test;
    public static String browser;

    static {
        try {
            excel = new ExcelReader(System.getProperty("user.dir") + "\\src\\test\\resources\\Excel\\testdata.xlsx");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Page() {
        if(driver == null) {

            try {
                fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\Config.properties");
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
            try {
                config.load(fis);
                log.debug("Config file Loaded !!!");
                appLogs.debug("Config file Loaded !!!");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\test\\resources\\properties\\OR.properties");
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
            try {
                OR.load(fis);
                log.debug("OR file Loaded !!!");
                appLogs.debug("OR file Loaded !!!");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }


            // Dynamic Browser for Jenkinds
            if(System.getProperty("browser") != null && !System.getProperty("browser").isEmpty()) {

                browser = System.getProperty("browser");

            } else {

                // fallback to config.properties
                browser = config.getProperty("browser");
            }


            config.setProperty("browser", browser);
            if(browser.equalsIgnoreCase("chrome")) {
                Map<String, Object> prefs = new HashMap<>();

                prefs.put("profile.default_content_setting_value.notifications", 2);
                prefs.put("credentials_enable_service", false);
                prefs.put("profile.password_manager_enabled", false);

                ChromeOptions options = new ChromeOptions();

                options.setExperimentalOption("prefs", prefs);

                options.setExperimentalOption(
                        "excludeSwitches",
                        Arrays.asList("enable-automation"));

                options.setExperimentalOption(
                        "useAutomationExtension",
                        false);

                options.addArguments("--disable-blink-features=AutomationControlled");

                options.addArguments("--disable-extensions");

                driver = new ChromeDriver(options);
                log.debug("Chrome Launched!!!");
                appLogs.debug("Chrome Launched!!!");

            } else if(browser.equalsIgnoreCase("firefox")) {
                Map<String, Object> prefs = new HashMap<>();

                prefs.put("profile.default_content_setting_value.notifications", 2);
                prefs.put("credentials_enable_service", false);
                prefs.put("profile.password_manager_enabled", false);

                FirefoxOptions options = new FirefoxOptions();

                options.addPreference("dom.webnotifications.enabled", false);

                options.addPreference("signon.rememberSignons", false);

                options.addPreference("browser.formfill.enable", false);

                options.addPreference("extensions.enabled", false);

                driver = new FirefoxDriver(options);
                log.debug("Firefox Launched!!!");
                appLogs.debug("Firefox Launched!!!");

            } else if(browser.equalsIgnoreCase("ie")) {

                InternetExplorerOptions options =
                        new InternetExplorerOptions();

                options.ignoreZoomSettings();
                options.introduceFlakinessByIgnoringSecurityDomains();

                driver = new InternetExplorerDriver(options);
                log.debug("Edge Launched!!!");
                appLogs.debug("Edge Launched!!!");
            }

            wait = new FluentWait<>(driver)
                    .withTimeout(Duration.ofSeconds(10))
                    .pollingEvery(Duration.ofSeconds(2))
                    .ignoring(NoSuchElementException.class);

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            menu = new SideBar();

        }
    }
    public boolean isElementPresent(By by) {
        try{
            driver.findElement(by);
            return true;
        }catch (NoSuchElementException s){
            return false;
        }
    }

    public void click(String locator){

        if (locator.endsWith("_CSS")) {
            driver.findElement(By.cssSelector(OR.getProperty(locator))).click();
        } else if (locator.endsWith("_XPATH")) {
            driver.findElement(By.xpath(OR.getProperty(locator))).click();
        } else if (locator.endsWith("_ID")) {
            driver.findElement(By.id(OR.getProperty(locator))).click();
        }
        log.debug("Clicking on an Element : " + locator);
        test.log(LogStatus.INFO, "Clicking on : "+locator);
    }

    public void type(String locator, String value) {
        if (locator.endsWith("_CSS")) {
            driver.findElement(By.cssSelector(OR.getProperty(locator))).sendKeys(value);
        } else if (locator.endsWith("_XPATH")) {
            driver.findElement(By.xpath(OR.getProperty(locator))).sendKeys(value);
        } else if (locator.endsWith("_ID")) {
            driver.findElement(By.id(OR.getProperty(locator))).sendKeys(value);
        }
        log.debug("Typing in an Element:" +locator + " And Entered this value: " + value);
        test.log(LogStatus.INFO, "Typing in  : "+locator+" entered value as " + value);
    }

    static WebElement dropdown;

    public void select(String locator, String value) {
        if (locator.endsWith("_CSS")) {
            dropdown = driver.findElement(By.cssSelector(OR.getProperty(locator)));
        } else if (locator.endsWith("_XPATH")) {
            dropdown = driver.findElement(By.xpath(OR.getProperty(locator)));
        } else if (locator.endsWith("_ID")) {
            dropdown = driver.findElement(By.id(OR.getProperty(locator)));
        }

        Select select = new Select(dropdown);
        select.selectByVisibleText(value);
        log.debug("Selecting from an Element : " + locator +" And Selected Value as: " + value);
        test.log(LogStatus.INFO, "Selecting from dropdown : "+locator+" value as " + value);
    }



    public static void verifyEquals(String expected, String actual) throws IOException {
        try{
            Assert.assertEquals(actual, expected);
        }catch (Throwable t) {
            TestUtilities.captureScreenshot();

            //ReportNG
            Reporter.log("<br>"+"Verification failure : "+t.getMessage()+"<br>");
            Reporter.log("<a target='_blank' href="+TestUtilities.screenshotName+"><img src="+TestUtilities.screenshotName+" height=200 width=200></img></a>");
            Reporter.log("<br>");
            Reporter.log("<br>");
            //Extent Report
            test.log(LogStatus.FAIL," Verification failed with exception: "+t.getMessage());
            test.log(LogStatus.FAIL, test.addScreenCapture(TestUtilities.screenshotName));

        }
    }

    public static void quit() {
        driver.quit();
    }
}
