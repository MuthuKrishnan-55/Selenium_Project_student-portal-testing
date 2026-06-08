package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FeedBackPage {
    WebDriver driver;
    By studentnameBox = By.id("studentName");
    By ratingBox = By.id("rating");
    By commentBox = By.id("comments");
    By submitButton = By.id("submitBtn");
    By message = By.id("message");
    By confirmcheckBox = By.id("confirm");
    public FeedBackPage(WebDriver driver){
        this.driver = driver;
    }
    public String getAttribute(String placeholder){
        return driver.findElement(studentnameBox).getAttribute("placeholder");
    }
    public String getAttribute1(String placeholder){
        return driver.findElement(commentBox).getAttribute("placeholder");
    }
    public void enterstudentname(String studentname){
        driver.findElement(studentnameBox).sendKeys(studentname);
    }
    public void enterrating(String rating){
        driver.findElement(ratingBox).sendKeys(rating);
    }
    public void entercomment(String comment){
        driver.findElement(commentBox).sendKeys(comment);
    }
    public void clicksubmit(){
        driver.findElement(submitButton).click();
    }
    public String getMessage(){
        return driver.findElement(message).getText();
    }
    public void clickconfirm(){
        driver.findElement(confirmcheckBox).click();
    }
     public void selectrating(){
        WebElement d = driver.findElement(ratingBox);
        Select option = new Select(d);
        option.selectByVisibleText("Excellent");

}
}