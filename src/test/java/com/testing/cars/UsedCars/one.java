package com.testing.cars.UsedCars;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;
//SwagLoginPage

import com.pages.BasePage;
 
public class one extends BasePage{
	//web elements
	@CacheLookup
	@FindBy(id="user-name") WebElement username;
	@FindBy(css="#password") WebElement password;
	@FindBy(how=How.XPATH, using="//input[@type='submit']") WebElement logbtn;
	//FindBys- AND
	@FindBys({
		@FindBy(id="user-name"),
		@FindBy(css = "#user-name")
	}) WebElement uname;
	//FindAll- OR
	@FindAll({
		@FindBy(css="#password"),
		@FindBy(xpath="//input[@placeholder=\"Password\"]"),
		@FindBy(name="password"),
		@FindBy(xpath= "//input[@type='']")
	}) WebElement passwd;
 
	public one(WebDriver driver){
//		this.driver = driver;
//		PageFactory.initElements(driver, this);    //this method connects find by annotation to our driver
	// driver instance is telling page ka object(driver) to initialize all elements
		super(driver);
	}
 
	public void enterData(String user, String pass) {
		username.sendKeys(user);
		password.sendKeys(pass);
		// base page method
//		enterText(username, user);
//		enterText(password, pass);
	}
	public void click() {
		//waitUntilClickable(logbtn);
		logbtn.click();
//		//base page method
//		click(logbtn);
	}
}