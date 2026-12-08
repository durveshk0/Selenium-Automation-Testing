package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class Dealership extends BasePage{

	public Dealership(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath=("//span[text()='Used cars ']")) WebElement startUse;
	@FindBy(xpath="//span[text()='Dealership Near Me']")WebElement Dealing;
	@FindBy(css="#uccityName")WebElement DealCity;
	@FindBy(css=".gs_ta_choice[data-value='Mumbai']")WebElement OgCity;
	@FindBy(css="button[name='go']")WebElement PressSearch;
	@FindBy(css="#ucLocalityName")WebElement LocalBox;
	@FindBy(css=".gs_ta_choice[data-value='Antop Hill, Mumbai']")WebElement Locality;
	@FindBy(css="div[class='gsc_col-xs-12 gsc_col-sm-8 gsc_col-md-8 gsc_col-lg-9 leftContainer'] li:nth-child(2)")WebElement CarFrame;
	@FindBy(xpath="//input[@id='userName']")WebElement userBtn;
	@FindBy(xpath="//div[@class='inputBox mtInput sellfield mobilenumbar margt25']//input[@class='mobile sellInput']")WebElement numBtn;
	
	
	public void Deal(String city, String locality, String name, String mobile, String testType) throws InterruptedException{
		hover(startUse);
		click(Dealing);
		click(DealCity);
		enterText(DealCity,city);
		click(OgCity);
		click(PressSearch);
		click(LocalBox);
		enterText(LocalBox,locality);
		waitUntilVisibility(Locality);
		click(Locality);
		waitUntilClickable(CarFrame);
		click(CarFrame);
		
		click(userBtn);
		enterText(userBtn,name);
		click(numBtn);
		enterText(numBtn,mobile);
		if(testType.equalsIgnoreCase("Negative")) {
		    Assert.assertTrue(mobile.length() < 10,"Negative test data not supplied");
		    Thread.sleep(2000);
		    return;
		}
		scrollBy(0,430);
		Thread.sleep(3000);
	}
}
