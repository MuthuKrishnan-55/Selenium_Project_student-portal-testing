package com.testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.pages.CourseEnquiryPage;

public class CourseEnquiryPageTest {

    WebDriver driver;
    CourseEnquiryPage courseEnquiry;


    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("file:///C:/Users/ajayk/OneDrive/Desktop/student-portal-testing-project/student-portal-testing-project/course-enquiry.html");
        courseEnquiry = new CourseEnquiryPage(driver);
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

    @Test
    public void titleTest() throws InterruptedException{
        String value = driver.getTitle();
        Assert.assertEquals(value, "Course Enquiry");
    }

    @Test
    public void studentNameplaceholderBox(){

        String value = courseEnquiry.getAttribute1("placeholder");
        Assert.assertEquals(value, "Enter student name");
    }

    @Test
    public void emailplaceholderBox(){

        String value = courseEnquiry.getAttribute2("placeholder");
        Assert.assertEquals(value, "Enter email");
    }

    @Test
    public void mobileplaceholderBox(){

        String value = courseEnquiry.getAttribute3("placeholder");
        Assert.assertEquals(value, "Enter mobile number");
    }

    @Test
    public void validateEmptyBox(){
        courseEnquiry.clickSubmit();

        String value = courseEnquiry.getMessage();
        Assert.assertEquals(value, "Student name is required");
    }

    @Test
    public void SubmitwithoutemailBox(){
        courseEnquiry.enterStudentName("student");
        courseEnquiry.clickSubmit();

        String value = courseEnquiry.getMessage();
        Assert.assertEquals(value, "Email is required");
    }

    @Test
    public void invalidemail(){
        courseEnquiry.enterStudentName("student");
        courseEnquiry.enterEmail("email.com");
        courseEnquiry.clickSubmit();

        String value = courseEnquiry.getMessage();
        Assert.assertEquals(value, "Invalid email format");
    }

    @Test
    public void invalidemobile(){
        courseEnquiry.enterStudentName("student");
        courseEnquiry.enterEmail("student@test.com");
        courseEnquiry.enterMobile("1234567");
        courseEnquiry.clickSubmit();

        String value = courseEnquiry.getMessage();
        Assert.assertEquals(value, "Mobile number should be exactly 10 digits");
    }

    @Test
    public void withoutCourse (){
        courseEnquiry.enterStudentName("student");
        courseEnquiry.enterEmail("student@test.com");
        courseEnquiry.enterMobile("7891234560");
        courseEnquiry.clickSubmit();

        String value = courseEnquiry.getMessage();
        Assert.assertEquals(value, "Course is required");
    }

    @Test
    public void withoutLearningmode(){
        courseEnquiry.enterStudentName("student");
        courseEnquiry.enterEmail("student@test.com");
        courseEnquiry.enterMobile("7891234560");
        courseEnquiry.clickSelectcourse();
        courseEnquiry.clickSubmit();

        String value = courseEnquiry.getMessage();
        Assert.assertEquals(value, "Learning mode is required");
    }

    @Test
    public void selectLearningmode(){
        courseEnquiry.enterStudentName("student");
        courseEnquiry.enterEmail("student@test.com");
        courseEnquiry.enterMobile("7891234560");
        courseEnquiry.clickSelectcourse();
        courseEnquiry.clickLearningmethod();
        courseEnquiry.clickSubmit();

        String value = courseEnquiry.getMessage();
        Assert.assertEquals(value, "Course enquiry submitted successfully");
    }
    
}