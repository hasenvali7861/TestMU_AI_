package baseCaps;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Properties;


public class BaseClass {
    public  WebDriver driver;
    public Properties properties;
    public Logger logger;

    @BeforeClass
    @Parameters({"OS","Browser"})
    public void testMUCapabilities(String os,String browser) throws Exception {
        FileReader file=new FileReader("./src//test//resources//config.properties");
        properties=new Properties();
        properties.load(file);
        logger= LogManager.getLogger(this.getClass());

        if (os.equals("Mac") && browser.equals("safari")) {
            SafariOptions browserOptions = new SafariOptions();
            browserOptions.setPlatformName("MacOS Tahoe");
            browserOptions.setBrowserVersion("26");
            HashMap<String, Object> ltOptions = new HashMap<String, Object>();
            ltOptions.put("username", properties.getProperty("username"));
            ltOptions.put("accessKey", properties.getProperty("accessKey"));
            ltOptions.put("visual", true);
            ltOptions.put("video", true);
            ltOptions.put("network", true);
            ltOptions.put("resolution", "1920x1080");
            ltOptions.put("build", "TestMUAI_Assignment_Mac_OS");
            ltOptions.put("project", "TestMU_AI_Safari");
            ltOptions.put("w3c", true);
            ltOptions.put("accessibility", true);
            ltOptions.put("plugin", "java-java");
            browserOptions.setCapability("LT:Options", ltOptions);
            driver=new RemoteWebDriver(new URL(properties.getProperty("hubURL")), browserOptions);
        }
        else if(os.equals("Windows") && browser.equals("Chrome")) {
            ChromeOptions browserOptions = new ChromeOptions();
            browserOptions.setPlatformName("Windows 11");
            browserOptions.setBrowserVersion("144.0");
            HashMap<String, Object> ltOptions = new HashMap<String, Object>();
            ltOptions.put("username", properties.getProperty("username"));
            ltOptions.put("accessKey", properties.getProperty("accessKey"));
            ltOptions.put("visual", true);
            ltOptions.put("video", true);
            ltOptions.put("network", true);
            ltOptions.put("resolution", "1920x1080");
            ltOptions.put("build", "TestMUAI_Assignment_Windows_OS");
            ltOptions.put("project", "TestMU_AI_Chrome");
            ltOptions.put("w3c", true);
            ltOptions.put("accessibility", true);
            ltOptions.put("plugin", "java-java");
            browserOptions.setCapability("LT:Options", ltOptions);
            driver=new RemoteWebDriver(new URL(properties.getProperty("hubURL")), browserOptions);
        }


        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(properties.getProperty("appURL"));
        driver.manage().window().maximize();
        captureScreen("Home_page");
    }
    @AfterClass
    public void tearDown(){
        driver.quit();
    }

    public void captureScreen(String tname) throws IOException {

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
        File targetFile=new File(targetFilePath);

        sourceFile.renameTo(targetFile);


    }

}
