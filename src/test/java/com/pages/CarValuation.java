package com.pages;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import com.parameter.ExcelValuation;

public class CarValuation extends BasePage{

	public CarValuation(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath=("//span[text()='Used cars ']")) WebElement startUse;
	@FindBy(xpath="//span[text()='Used Car Valuation']")WebElement UsedCarValue;
	
	@FindBy(xpath="//span[normalize-space()='Select brand']")WebElement DropBrand;
	@FindBy(css="input[placeholder='Search brand']")WebElement SearchBrand;
	@FindBy(xpath="//button[@class='valMenuItem']")WebElement FinalBrand;
	
	@FindBy(xpath="//button[@class='control placeholder']")WebElement Dropyear;
	@FindBy(xpath="//input[@placeholder='Search year']")WebElement SearchYear;
	@FindBy(xpath="//button[normalize-space()='2025']")WebElement FinalYear;
	
	@FindBy(xpath="//span[normalize-space()='Select model']")WebElement DropModel;
	@FindBy(xpath="//input[@placeholder='Search model']")WebElement SearchModel;
	@FindBy(xpath="//span[text()='Baleno']")WebElement FinalModel;
	
	@FindBy(xpath="//span[normalize-space()='Select variant']")WebElement DropVariant;
	@FindBy(xpath="//input[@placeholder='Search variant']")WebElement SearchVariant;
	@FindBy(xpath="//*[contains(text(),'Maruti Suzuki Baleno 2022-2026 Alpha AMT')]")WebElement FinalVariant;
	
	@FindBy(css="input[placeholder='City or pincode']")WebElement DropPincode;
	@FindBy(css="div[class='field fieldOpen'] button:nth-child(1)")WebElement Pincode;
	@FindBy(css=".valMenuItem.valMenuEmpty")WebElement pinCodeError;
	@FindBy(xpath="//input[@inputmode='numeric']")WebElement kilometers;
	
	@FindBy(xpath="//span[normalize-space()='1st owner']")WebElement DropOwner;
	@FindBy(xpath="//button[normalize-space()='Second owner']")WebElement ownership;
	
	@FindBy(xpath="//button[normalize-space()='Check value']")WebElement CheckValue;
	@FindBy(xpath="//img[@loading='eager']") WebElement Home;
	
	public void clickValuation(int rowNum) throws InterruptedException {
	try {
		click(Home);
		String brand = ExcelValuation.getData(rowNum, 0);
		String year = ExcelValuation.getData(rowNum, 1);
		String model = ExcelValuation.getData(rowNum, 2);
		String variant = ExcelValuation.getData(rowNum, 3);
		String pincode = ExcelValuation.getData(rowNum, 4);
		String km = ExcelValuation.getData(rowNum, 5);
		String testType = ExcelValuation.getData(rowNum, 6);
		
		hover(startUse);
		click(UsedCarValue);
		scrollIntoView(DropBrand);
		Thread.sleep(1000);
		click(DropBrand);
		waitUntilVisibility(SearchBrand);
		enterText(SearchBrand, brand);
		pressEnter(SearchBrand);
		click(FinalBrand);
		
		click(Dropyear);
		waitUntilVisibility(SearchYear);
		enterText(SearchYear, year);
		pressEnter(SearchYear);
		click(FinalYear);
		
		click(DropModel);
		waitUntilVisibility(SearchModel);
		enterText(SearchModel,model);
		pressEnter(SearchModel);
		click(FinalModel);
		
		click(DropVariant);
		waitUntilVisibility(SearchVariant);
		enterText(SearchVariant,variant);
		pressEnter(SearchVariant);
		waitUntilClickable(FinalVariant);
		click(FinalVariant);
		
		click(DropPincode);
		enterText(DropPincode,pincode);
		
		if(testType.equalsIgnoreCase("Negative")) {
		    Thread.sleep(1000);
		    Assert.assertTrue(pinCodeError.isDisplayed(),"Invalid pincode validation message not displayed");
		    Thread.sleep(1000);		    
		    return;
		}
		waitUntilClickable(Pincode);
		click(Pincode);
		
		click(kilometers);
		kilometers.sendKeys(String.valueOf(km));	
		
		click(DropOwner);
		click(ownership);
		
		waitUntilClickable(CheckValue);
		click(CheckValue);
		scrollBy(0,-300);
		Thread.sleep(3000);
	}catch( Exception e) {
		System.out.println("Error in Car Valuation Flow : "+ e.getMessage());
	}
		
}
}
