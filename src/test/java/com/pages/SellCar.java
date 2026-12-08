package com.pages;


import java.io.IOException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import com.parameter.Excelsell;

public class SellCar extends BasePage{
	public SellCar(WebDriver driver) {
        super(driver);
    }
	
	@FindBy(xpath=("//span[normalize-space()='Used cars']"))WebElement startUse;
    @FindBy(css="a[title='Sell My Car']")WebElement sellCarBtn;
    @FindBy(xpath="//input[contains(@name,'RegName')]")WebElement InputReg;
    @FindBy(id="sellYourCar")WebElement Sellclick;
    @FindBy(css="div[title='20,000 Km - 30,000 Km'] div[class='text ']")WebElement SelectKM;
    @FindBy(xpath="//input[@id='location']")WebElement Pincode;
    @FindBy(css=".button.use_my_current_location.primary")WebElement Continue;
    @FindBy(xpath="//i[@class='icon-deletearrow']")WebElement pop;
    public void navigateToSellCar() throws InterruptedException, IOException {
 
    		hover(startUse);
    	    click(sellCarBtn);
    	    String RegNo = Excelsell.getData(1, 0);
            String Pin = Excelsell.getData(1, 1);
    	    waitUntilVisibility(InputReg);
    	    scrollIntoView(InputReg);
    	    enterText(InputReg, RegNo);
    	    waitUntilClickable(Sellclick);
    	    click(Sellclick);
    	    click(SelectKM);
    	    enterText(Pincode,Pin);
    	    driver.switchTo().activeElement().sendKeys(Keys.ENTER);
    	    Assert.assertEquals(Pincode.getAttribute("value"),Pin,"Pincode was not entered correctly");
    	    click(Continue);
    	    click(pop);
    	    Esc();
    	    Thread.sleep(3000);
    }
}
