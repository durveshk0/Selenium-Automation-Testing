package com.test;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.pages.AISearch;
import com.parameter.DataProviderInput;
import com.utils.ExtentManager;
import com.utils.screenshot;

public class SearchCP  {
    private static ExtentReports extent = ExtentManager.getInstance();
    
    /* Test Case=7
     * Created By: Durvesh
     * Reviewed By: SME
     * Motive: Perform AI-powered search using different search inputs and
     * validate results through parallel and cross-browser execution.
     */
    
    @Test(dataProvider = "searchText", dataProviderClass = DataProviderInput.class)
    public void Search(String browser, String searchText) throws Exception {
        WebDriver driver = null;
        // Create a test entry in the Extent Report for each DataProvider iteration
        ExtentTest test = extent.createTest("CarDekho AI Search - " + searchText + " [" + browser + "]");
        try {
            if (browser.equalsIgnoreCase("chrome")) {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications");
                driver = new ChromeDriver(options);
                test.log(Status.INFO, "Launched Chrome Browser");
            } else if (browser.equalsIgnoreCase("edge")) {
                EdgeOptions options = new EdgeOptions();
                HashMap<String, Object> prefs = new HashMap<>();
                prefs.put("profile.default_content_setting_values.notifications", 2);
                options.setExperimentalOption("prefs", prefs);
                driver = new EdgeDriver(options);
                test.log(Status.INFO, "Launched Edge Browser");
            } else {
                test.log(Status.FAIL, "Unsupported browser: " + browser);
                throw new IllegalArgumentException("Unsupported browser: " + browser);
            }

            driver.manage().window().maximize();
            driver.get("https://www.cardekho.com/");
            test.log(Status.INFO, "Navigated to CarDekho homepage");
            AISearch ai = new AISearch(driver);
            ai.Examine(searchText);
            test.log(Status.INFO, "Executed search for: " + searchText);
            String fileName = searchText.replace(" ", "_");

            String screenshotPath = screenshot.capture(driver, fileName);

            test.log(Status.PASS,"Search completed successfully",MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());     
        } catch (Exception e) {
            test.log(Status.FAIL, "Test failed due to exception: " + e.getMessage());

            if (driver != null) {
                try {
                	String failFileName = "FAIL_" + searchText.replace(" ", "_");
                	String failPath = screenshot.capture(driver, failFileName);
                	test.fail("Failure Screenshot",MediaEntityBuilder.createScreenCaptureFromPath(failPath).build());
                } catch (Exception ex) {
                    test.log(Status.WARNING, "Could not capture failure screenshot: " + ex.getMessage());
                }
            }
            throw e; // Re-throw so TestNG marks the test as failed
        } finally {
            if (driver != null) {
                driver.quit();
                test.log(Status.INFO, "Closed browser");
            }
        }
    }

    @AfterClass
    public void tearDownReport() {
        // Writes everything to the HTML report file
        if (extent != null) {
            extent.flush();
        }
    }
    
    //Assertion validates that the correct search query is entered into the AI Search box before performing the search
}