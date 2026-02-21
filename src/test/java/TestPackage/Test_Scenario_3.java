package TestPackage;

import PageObjects.HomePage;
import PageObjects.InputFormSubmitPage;
import baseCaps.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.IOException;

@Test

public class Test_Scenario_3 extends BaseClass {
    public void test_case_3() throws Exception{
        logger.info("**** Starting Scenario_3 TestCase ****");

        HomePage homePage=new HomePage(driver);
        homePage.clickInputFormSubmission();

        captureScreen("InputFormSubmit_page_");
        InputFormSubmitPage input=new InputFormSubmitPage(driver);
        input.clickSubmit();
        WebElement firstNameField = driver.findElement(By.name("name"));
        String validationMessage = firstNameField.getAttribute("validationMessage");

        if (validationMessage.equals("Please fill out this field.")){
            Assert.assertEquals(validationMessage,"Please fill out this field.");
        }else {
            Assert.assertEquals(validationMessage,"Fill out this field");
        }

        logger.info("Entering details in the specified fields");
        input.enterName("HASENVALI");
        input.enterEmail("hasenvali7861@gmail.com");
        input.enterPassword("Hasen123");
        input.enterCompany("Test MU AI");
        input.enterWebsite("testmuai.com");
        input.selectCountry("India");
        input.enterCity("Kanagala");
        input.enterAddress1("Guntur");
        input.enterAddress2("Bapatla");
        input.enterState("Andhra Pradesh");
        input.enterZip("522259");
        input.clickSubmit();


        captureScreen("Scenario_3_");


        if (input.getSuccessMessage().equals("Thanks for contacting us, we will get back to you shortly.")){
            System.out.println("Test Passed");
        }
        else{
            System.out.println("Test Failed");
            logger.error("TestCase Failed...");
            logger.debug("Debug Logs...");
        }
        Assert.assertEquals(input.getSuccessMessage(),"Thanks for contacting us, we will get back to you shortly.");

        logger.info("**** Finished Scenario_3 TestCase ****");

    }
}
