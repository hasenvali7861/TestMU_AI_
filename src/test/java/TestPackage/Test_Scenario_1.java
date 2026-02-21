package TestPackage;

import PageObjects.HomePage;
import PageObjects.SimpleFormDemoPage;
import baseCaps.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

@Test
public class Test_Scenario_1 extends BaseClass {
    public void testCase_1() throws Exception{
        logger.info("**** Starting Scenario_1 TestCase ****");
        //Step 1
        HomePage hp = new HomePage(driver);

        //Step 2
        logger.info("Clicked on Sample Demo Form...");
        hp.clickSimpleDemoForm();

        //Step 3
        String currentURL= driver.getCurrentUrl();
        captureScreen("Simple_form_demo_page_");
        boolean flag=currentURL.contains("simple-form-demo");
        logger.info("Validating url that contains simple-form-demo text...");
        Assert.assertTrue(flag);

        //Step 4,5
        String data= "Welcome to TestMu AI";

        logger.info("Entering text in the fiels as "+data+"  ...");
        SimpleFormDemoPage sfd=new SimpleFormDemoPage(driver);
        sfd.enterUserMessage(data);

        //step 6,7
        sfd.clickGetCheckedValue();
        if (sfd.getYourMessage().equals(data)){
            System.out.println("Test passed ");
        }else {
            logger.error("TestCase Failed...");
            logger.debug("Debug Logs...");
            System.out.println("Test Failed");
        }

        captureScreen("Scenario_1_passed_");
        Assert.assertEquals(sfd.getYourMessage(),data);
        logger.info("**** Finished Scenario_1 TestCase ****");

    }


}
