package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UsedCarEMI extends BasePage{

	public UsedCarEMI(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath=("//span[normalize-space()='Used cars']")) WebElement startUse;
	@FindBy(xpath="//span[contains(text(),'Used Cars In Your City')]")WebElement UsedCity;
	@FindBy(xpath="//span[@class='innerSpan'][normalize-space()='Mumbai']")WebElement citi;
	@FindBy(css = "span.gsc_overlay1.open")	WebElement overlay;
	@FindBy(xpath="//span[text()='Select City']")WebElement citypops;
	@FindBy(xpath="//input[@id='cityName']")WebElement citySearch;
	@FindBy(css=".gs_ta_choice[data-value='Mumbai']")	WebElement mumOption;
	@FindBy(xpath="(//h3[contains(@class,'srpRevampTitle')]/a)[4]")WebElement SecondCar;	
	@FindBy(xpath="//button[contains(@class,'vdpFinanceCard__cta')]")WebElement financeSection;
	@FindBy(xpath="//button[@aria-label='Raise rate']")WebElement plusRate;
	@FindBy(xpath="//div[@class='pageBackground']")WebElement frame;	
	@FindBy(xpath="//input[@type='range']")	WebElement range;
	@FindBy(xpath="//button[normalize-space()='1 yrs']") WebElement tenure;
	@FindBy(xpath="//button[@class=\"vdpFinanceCard__link\"]")WebElement view;
	
	public void clickEMI() throws InterruptedException{
		hover(startUse);
	    hover(UsedCity);
	    waitUntilVisibility(citi);
	    jsClick(citi);
	    actionClick(citypops);    

	    waitUntilVisibility(citySearch);
	    enterText(citySearch, "Mumbai");

	    waitUntilClickable(mumOption);
	    jsClick(mumOption);
	    waitUntilVisibility(SecondCar);

	    String parent = driver.getWindowHandle();
	    scrollBy(0,400);
	    scrollIntoView(SecondCar);
	    jsClick(SecondCar);

	    for (String handle : driver.getWindowHandles()) {
	        if (!handle.equals(parent)) {
	            driver.switchTo().window(handle);
	            break;
	        }
	    }
	    System.out.println(driver.getCurrentUrl());
	    System.out.println(driver.getTitle());
	    waitUntilVisibility(financeSection);
	    scrollIntoView(financeSection);
		waitUntilVisibility(plusRate);
		scrollIntoView(plusRate);
		
		waitUntilVisibility(range);
		moveSlider(range,100);
		
		waitUntilVisibility(tenure);
		click(tenure);
		
		waitUntilVisibility(view);
		click(view);
	    Thread.sleep(10000);
	}


}
