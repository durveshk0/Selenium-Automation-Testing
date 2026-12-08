package com.setup;
import java.io.IOException;
import java.lang.reflect.Method;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.pages.BuyUsedCars;
import com.pages.CarValuation;
import com.pages.Dealership;
import com.pages.SellCar;
import com.pages.UsedCarEMI;
import com.parameter.PropertyReader;
import com.utils.ExtentManager;
import com.utils.screenshot;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	protected static ExtentReports extent;
	protected ExtentTest test;
	protected PropertyReader reader;
	ChromeOptions options;
	EdgeOptions eoptions;
	protected WebDriver driver;
	protected BuyUsedCars ope;
	protected SellCar seel;
	protected CarValuation uc;
	protected UsedCarEMI fb;
	protected Dealership dne;

	@BeforeSuite
	public void setupReport() {
		extent = ExtentManager.getInstance();
	}

	@BeforeTest
	public void initializeDriver() {
		reader = new PropertyReader();
		String browser = reader.getProperty("browser1");
		String url = reader.getProperty("url");
		if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			options = new ChromeOptions();
			options.addArguments("--start-maximized");
			options.addArguments("Incognito");
			options.addArguments("disable-notifications");
			options.addArguments("disable-popup-blocking");
			options.addArguments("deny-permission-prompts");
			driver = new ChromeDriver(options);
		}
		else if (browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			eoptions = new EdgeOptions();
			eoptions.addArguments("--start-maximized");
			eoptions.addArguments("Incognito");
			eoptions.addArguments("disable-notifications");
			eoptions.addArguments("disable-popup-blocking");
			eoptions.addArguments("deny-permission-prompts");
			driver = new EdgeDriver(eoptions);
		}
		driver.get(url);
		ope = new BuyUsedCars(driver);
		seel = new SellCar(driver);
		uc = new CarValuation(driver);
		fb = new UsedCarEMI(driver);
		dne = new Dealership(driver);
	}
	@BeforeMethod
	public void createMethod(Method method) {
		test = extent.createTest(method.getName());
	}
	@AfterMethod
	public void reportResult(ITestResult result) throws IOException {
		String screenshotpath = screenshot.capture(driver, result.getMethod().getMethodName());
		if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, "Test Passed");
			test.addScreenCaptureFromPath(screenshotpath);
		}
		else if (result.getStatus() == ITestResult.FAILURE) {
			test.fail(result.getThrowable().getMessage());
			test.addScreenCaptureFromPath(screenshotpath);
		}
		else if (result.getStatus() == ITestResult.SKIP) {
			test.skip(result.getThrowable());
			test.addScreenCaptureFromPath(screenshotpath);
		}
	}
	@AfterSuite
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
		extent.flush();
	}
}
