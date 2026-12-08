package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js ;
	Actions act;
	
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		this.js = (JavascriptExecutor) driver;
		this.act =  new Actions(driver);
	}
	
	public void waitUntilClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)); //wait before clicking the element
	}
	
	public void waitUntilVisibility(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element)); // to check visibility of element
	}
	
	public void enterText(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));  // wait until the visibility of element
		element.sendKeys(text);
	}
	
	public void hover(WebElement element) {
        act.moveToElement(element).perform(); // hover to particular element
    }
	
	public void scrollIntoView(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block:'center'});",element); //scroll to the view of element
    }
	
	public void scrollBy(int x, int y) {
        js.executeScript("window.scrollBy(arguments[0],arguments[1]);", x, y); // scroll by co-ordinates
    }
	
	public void pressEnter(WebElement element) {
        element.sendKeys(Keys.ENTER);   //sendKeys of actions which send keys to perform that operation
    }
	public void Esc() {
	    act.sendKeys(Keys.ESCAPE).perform();   // escape action to remove unexpected Alerts/pop-up
	}
	
	public void moveSlider(WebElement slider, int pixels) {
	    act.clickAndHold(slider).moveByOffset(pixels, 0).release().perform();  //click and hold for slidebar in EMI code
	}
	
	public void jsClick(WebElement element) {
	    js.executeScript("arguments[0].click();",element);   // Js click for hidden buttons and elements
	}
	public void click(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)); // normal click and wait 
		element.click();
	}
	public void actionClick(WebElement element) {
	    act.moveToElement(element).click().perform(); //action click which execute on perform 
	}
}

