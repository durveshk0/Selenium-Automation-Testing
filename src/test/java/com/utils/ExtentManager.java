package com.utils;
 
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
 
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
 
public class ExtentManager {
	public static ExtentReports extent;
	public static ExtentReports getInstance() {
		if(extent == null) {	//optional
		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
		String reportPath = System.getProperty("user.dir")+"/target/ExtentReports/TestReport_"+timestamp+".html";
		ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
		spark.config().setDocumentTitle("Automation Report");
		spark.config().setReportName("Swag Labs Automation");
		spark.config().setTheme(Theme.DARK);
		spark.config().setTimeStampFormat("dd/mm/yyyy hh:mm:ss");
		extent = new ExtentReports();
		extent.attachReporter(spark);
		// Optional
		extent.setSystemInfo("Tester", "Durvesh");
		extent.setSystemInfo("Environment", "Sprint");
		extent.setSystemInfo("Operating System", System.getProperty("os.name"));
		}
		return extent;
	}
}