package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CourseEnquiryPage {
    WebDriver driver;

    By studentNameBox = By.id("studentName");
    By emailBox = By.id("email");
    By mobileBox = By.id("mobile");
    By submitButton = By.id("submitBtn");
    By messageBox = By.id("message");
    By courseBox = By.id("course");
    By onlineBox =By.id("online");

    public CourseEnquiryPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterStudentName(String studentName){
        driver.findElement(studentNameBox).sendKeys(studentName);
    }

    public void enterEmail(String email){
        driver.findElement(emailBox).sendKeys(email);
    }

    public void enterMobile(String mobile){
        driver.findElement(mobileBox).sendKeys(mobile);
    }

    public void clickSubmit(){
        driver.findElement(submitButton).click();
    }

    public String getMessage(){
        return driver.findElement(messageBox).getText();
    }

    public String getAttribute1(String placeholder) {
        return driver.findElement(studentNameBox).getAttribute(placeholder);
    }

    public String getAttribute2(String placeholder) {
        return driver.findElement(emailBox).getAttribute(placeholder);
    }
    public String getAttribute3(String placeholder) {
        return driver.findElement(mobileBox).getAttribute(placeholder);
    }

    public void clickSelectcourse(){
        WebElement we = driver.findElement(courseBox);
        Select option =new Select(we);
        option.selectByValue("Java Full Stack");
    }

    public void clickLearningmethod(){
        driver.findElement(onlineBox).click();
    }

    

    

}