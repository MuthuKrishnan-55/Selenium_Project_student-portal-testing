package com.testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.pages.FeeCalculatorPage;

public class FeeCalculatorPageTest {
    WebDriver driver;
    FeeCalculatorPage feeCalculator;
    
    @BeforeMethod
    public void setup(){
        driver=new ChromeDriver();
        driver.get("file:///C:/Users/ajayk/OneDrive/Desktop/student-portal-testing-project/student-portal-testing-project/fee-calculator.html");
        feeCalculator = new FeeCalculatorPage(driver);
    }
    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }
    @Test
    public void verifypagetitle(){
        String value=driver.getTitle();
        Assert.assertEquals(value,"Fee Calculator");
    }
    @Test
    public void verifydisplayplaceholder(){
        String value=feeCalculator.getAttribute("placeholder");
        Assert.assertEquals(value,"Enter discount percentage");
    }
    @Test
    public void calculatewithoutcourse(){
        feeCalculator.clickcalculate();
        String value=feeCalculator.getMessage();
        Assert.assertEquals(value,"Course is required");
    }
    @Test
    public void calculatewithoutdiscount(){
        feeCalculator.selectcourse();
        feeCalculator.clickcalculate();
        String value=feeCalculator.getMessage();
        Assert.assertEquals(value,"Discount is required");
    }
    @Test
    public void alphabetindiscount(){
        feeCalculator.selectcourse();
        feeCalculator.enterdiscount("abc");
        feeCalculator.clickcalculate();
        String value=feeCalculator.getMessage();
        Assert.assertEquals(value,"Discount should be a number");
    }
    @Test
    public void discountbelowzero(){
        feeCalculator.selectcourse();
        feeCalculator.enterdiscount("-33");
        feeCalculator.clickcalculate();
        String value=feeCalculator.getMessage();
        Assert.assertEquals(value,"Discount should be between 0 and 50");

    }
    @Test
    public void discountabovesixty(){
        feeCalculator.selectcourse();
        feeCalculator.enterdiscount("51");
        feeCalculator.clickcalculate();
        String value=feeCalculator.getMessage();
        Assert.assertEquals(value,"Discount should be between 0 and 50");
    }
    @Test
    public void calculatefullstackfee(){
        feeCalculator.selectcourse();
        feeCalculator.enterdiscount("10");
        feeCalculator.clickcalculate();
        String value=feeCalculator.getresult();
        Assert.assertEquals(value,"Final Fee: Rs.27000");
    }
    @Test
    public void calculateSoftwareTestFee(){
        feeCalculator.selectcourse1();
        feeCalculator.enterdiscount("20");
        feeCalculator.clickcalculate();
        String value=feeCalculator.getresult();
        Assert.assertEquals(value,"Final Fee: Rs.20000");
    }


}