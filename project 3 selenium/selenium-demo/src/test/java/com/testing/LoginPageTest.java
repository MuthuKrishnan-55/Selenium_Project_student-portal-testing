package com.testing;

import java.nio.channels.SelectionKey;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.google.common.base.Equivalence;
import com.pages.LoginPage;

public class LoginPageTest {

    WebDriver driver;
    LoginPage login;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
         driver.get("file:///C:/Users/ajayk/OneDrive/Desktop/student-portal-testing-project/student-portal-testing-project/index.html");
         login=new LoginPage(driver);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }
    @Test
    public void validateTitlePageTest()
    {
       String value= driver.getTitle();
       Assert.assertEquals(value, "Student Portal Login");
    }
    @Test
    public void validateUsernameplaceHolTest(){
    
        String value = login.getAttribute("placeholder");
        Assert.assertEquals(value, "Enter username");      
}
    @Test
    public void validatePasswordplaceHolTest(){
    
        String value = login.getAttribute2("placeholder");
        Assert.assertEquals(value, "Enter password");  
    }
    @Test
    public void validateWithoutUsernameTest(){
        login.clickLogin();
        String value = login.getMessage();
        Assert.assertEquals(value, "Username is required");      
}

    @Test
    public void validateWithoutPasswordTest(){
       
        login.enterUsername("ghbh");
        login.clickLogin();

        String value = login.getMessage();
        Assert.assertEquals(value, "Password is required");      
}
    @Test
    public void validateinvalidUsernameTest(){
       
        login.enterUsername("ghbh");
        login.enterPassword("Student@123");
        login.clickLogin();

        String value = login.getMessage();
        Assert.assertEquals(value, "Invalid username");      
}
    @Test
    public void validateinvaliPasswordTest(){
       
        login.enterUsername("student");
        login.enterPassword("Student@3");
        login.clickLogin();

        String value = login.getMessage();
        Assert.assertEquals(value, "Invalid password");      
}
@Test
public void validateValidcredentialsTest(){
    login.enterUsername("student");
    login.enterPassword("Student@123");
    login.clickLogin();

    String value=driver.getTitle();
    Assert.assertEquals(value, "Student Dashboard");
} 
}