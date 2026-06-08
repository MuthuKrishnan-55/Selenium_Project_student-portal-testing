package com.testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.pages.FeedBackPage;

public class FeedBackPageTest {
     WebDriver driver;
    FeedBackPage feedback;
    
    @BeforeMethod
    public void setup(){
        driver=new ChromeDriver();
        driver.get("file:///C:/Users/ajayk/OneDrive/Desktop/student-portal-testing-project/student-portal-testing-project/feedback.html");
        feedback = new FeedBackPage(driver);
    }
    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }
    @Test
    public void verifypagetitle(){
        String value=driver.getTitle();
        Assert.assertEquals(value,"Student Feedback");
    }
    @Test
    public void verifydisplayplaceholder(){
        String value=feedback.getAttribute("placeholder");
        Assert.assertEquals(value,"Enter student name");
    }
    @Test
    public void verifycommentplaceholder(){
        String value=feedback.getAttribute1("placeholder");
        Assert.assertEquals(value,"Enter your comments");
    }
    @Test
    public void submitwithoutdata(){
        feedback.clicksubmit();
        String value=feedback.getMessage();
        Assert.assertEquals(value,"Student name is required");
    }
    @Test
    public void submitwithoutrating(){
        feedback.enterstudentname("sabari");
        feedback.clicksubmit();
        String value=feedback.getMessage();
        Assert.assertEquals(value,"Rating is required");
    }
    @Test
    public void submitlessthan10character(){
        feedback.enterstudentname("sabari");
        feedback.selectrating();
        feedback.entercomment("abcde");
        feedback.clicksubmit();
        String value=feedback.getMessage();
        Assert.assertEquals(value,"Comments should be minimum 10 characters");

    }
    @Test
    public void submitwithoutconfirmbox(){
        feedback.enterstudentname("sabari");
        feedback.selectrating();
        feedback.entercomment("goodcoursejava");
        feedback.clicksubmit();
        String value=feedback.getMessage();
        Assert.assertEquals(value,"Please confirm your feedback");
    }
    @Test
    public void submitfeedback(){
        feedback.enterstudentname("sabari");
        feedback.selectrating();
        feedback.entercomment("goodcoursejava");
        feedback.clickconfirm();
        feedback.clicksubmit();
        String value=feedback.getMessage();
        Assert.assertEquals(value,"Feedback submitted successfully");
    }
}