package com.pages;


import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import com.parameter.PropertyReader;

public class BuyUsedCars extends BasePage {

	public BuyUsedCars(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath=("//span[text()='Used cars ']")) WebElement startUse;
	@FindBy(partialLinkText="Buy Used Cars")WebElement BuyButton;
	@FindBy(xpath=("//span[@data-selectcity='true']"))WebElement loco;
	@FindBy(id="cityName")WebElement selectCity;
	@FindBy(xpath = "(//div[@class='CTAorange'])[1]")WebElement buyAgain;
	@FindBy(xpath="//div[@title='₹5 - ₹8 Lakh']//span[contains(@class,'checkmark')]")WebElement PriceRange;
	@FindBy(xpath="//div[contains(@title,'Jeep')]//span[contains(@class,'checkmark')]")WebElement BrandSearch;
	@FindBy(css="div[class='sort-widget'] select")WebElement Relevance;
	@FindBy(css="option[value='5']")WebElement KmLH;
	@FindBy(css="option[value='6']")WebElement ModelNH;
	
	
	public void hoverOnServices() throws InterruptedException {

	    hover(startUse);
	    click(BuyButton);
	   
	    waitUntilClickable(loco);
	    click(loco);

	    waitUntilClickable(selectCity);
	    click(selectCity);
	    String city = new PropertyReader().getProperty("city");
	    enterText(selectCity, city);

	    Thread.sleep(1000);
	    driver.switchTo().activeElement().sendKeys(Keys.ENTER);

	    Thread.sleep(3000);
	    waitUntilClickable(buyAgain);
	    click(buyAgain);
	    
	    waitUntilClickable(Relevance);
	    click(Relevance);
	    Assert.assertTrue(Relevance.isDisplayed(),"Relevance filter is not displayed");
	    
	    click(KmLH);
	    click(Relevance);
	    click(ModelNH);
	    scrollBy(0,300);
	    Thread.sleep(2000);
	}
	    
	    
   public void filterapply() throws InterruptedException{
	    Thread.sleep(5000);
	    waitUntilVisibility(PriceRange);
	    scrollIntoView(PriceRange);
	    click(PriceRange);

	     scrollBy(0, 700);
	     waitUntilVisibility(BrandSearch);
	     scrollIntoView(BrandSearch);
	     click(BrandSearch);
	     Assert.assertTrue(driver.getCurrentUrl().contains("used"),"Used car page not loaded");
	     Thread.sleep(1000);
	   }
	}


