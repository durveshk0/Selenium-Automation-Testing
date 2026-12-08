package com.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class AISearch extends BasePage {

    public AISearch(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "(//div[contains(@class,'selected')])[1]")WebElement start;
    @FindBy(xpath = "//div[@class='dropdown-menu']//div[text()='All']")WebElement choose;
    @FindBy(id = "cardekhosearchtext")WebElement search;

    public void Examine(String searchText) throws Exception {

        Thread.sleep(3000);
        System.out.println("Clicking AI Search");
        jsClick(start);
        Thread.sleep(2000);
        System.out.println("Clicking All");
        jsClick(choose);
        Thread.sleep(2000);
        System.out.println("Clicking Search Box");
        jsClick(search);
        Thread.sleep(1000);
        search.clear();
        search.sendKeys(searchText);
        Assert.assertEquals(search.getAttribute("value"), searchText,"Search text is not entered correctly");
        System.out.println(search.getAttribute("value"));
        Thread.sleep(2000);
        search.sendKeys(Keys.ENTER);
        Thread.sleep(5000);
        scrollBy(0,500);
        Thread.sleep(10000);
        }
}