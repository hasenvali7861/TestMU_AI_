package TestPackage;


import PageObjects.DragAndDropSlider;
import PageObjects.HomePage;
import baseCaps.BaseClass;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

@Test
public class Test_Scenario_2 extends BaseClass {

    public void test_Case_2() throws Exception{
        HomePage homePage=new HomePage(driver);

        //Step 1
        logger.info("**** Starting Scenario_2 TestCase ****");
        homePage.clickDragAndDDropSliders();
        captureScreen("DragAndDrop_page_");
        DragAndDropSlider dds=new DragAndDropSlider(driver);
        dds.setSliderValue(95);

        captureScreen("Scenario_2_passed_");

        String output = dds.getSliderOutput();
        if (output.equals("95")){
            System.out.println("Test Passed");
        }else {
            System.out.println("Test Failed");
            logger.error("TestCase Failed...");
            logger.debug("Debug Logs...");
        }

        Assert.assertEquals(output,"95");

        logger.info("**** Finished Scenario_2 TestCase ****");



    }
}
