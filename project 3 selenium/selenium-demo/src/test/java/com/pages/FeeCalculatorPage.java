package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FeeCalculatorPage {

    WebDriver driver;   
    By discountBox = By.id("discount");
    By calculateButton = By.id("calculateBtn");
    By messageBox = By.id("message");
    By courseBox=By.id("course");
    By result = By.id("result");

    public FeeCalculatorPage(WebDriver driver){
        this.driver = driver;
    }
    public String getAttribute(String placeholder){
        return driver.findElement(discountBox).getAttribute("placeholder");
    }
    public void clickcalculate(){
        driver.findElement(calculateButton).click();
    }
    public void enterdiscount(String discount){
            driver.findElement(discountBox).sendKeys(discount);
            
    }
    public String getMessage(){
        return driver.findElement(messageBox).getText();
    }
    public void selectcourse(){
        WebElement s = driver.findElement(courseBox);
        Select option = new Select(s);
        option.selectByVisibleText("Java Full Stack - Rs.30000");
    }
    public void selectcourse1(){
        WebElement d = driver.findElement(courseBox);
        Select option = new Select(d);
        option.selectByVisibleText("Software Testing - Rs.25000");
    }
    public String getresult(){
        return driver.findElement(result).getText();
    }
   
}