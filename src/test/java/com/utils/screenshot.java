package com.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
public class screenshot {
	public static String capture(WebDriver driver, String filename) throws IOException {
		String timestamp = new SimpleDateFormat("yyyy-mm-dd HH-mm-ss").format(new Date());
		String path = System.getProperty("user.dir")+"/target/Screenshots/"+filename+timestamp+".png";	//1st way to create directory
		// if Screenshots or target is already present, it wont create a new method
		// if we dont give timestamps, old file will override the new one
//		String path1 = "./target/Screenshot";	//2nd way
		File src2 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src2, new File(path));
		return path;	// we need path for our report to pick the path to paste the ss.
	}
}