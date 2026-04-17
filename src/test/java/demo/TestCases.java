package demo;
import java.util.List;
// import java.util.List;
import java.util.Arrays;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;
import java.time.Duration;
import org.testng.Assert;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }







@Test
public void testCase01() throws InterruptedException{

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));

    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

     Thread.sleep(2000);

    WebElement nameField=driver.findElement(By.xpath("(//input[@class='whsOnd zHQkBf'])[1]"));

    Wrappers.enterText(driver,nameField,"Crio Learner");

    System.out.println("NameFiled is filled with given name");

    WebElement explanationfield= driver.findElement(By.xpath("//textarea[@class='KHxj8b tL9Q4c']"));

    Wrappers.enterText(driver,explanationfield,"I want to be the best QA Engineer!"+System.currentTimeMillis()/1000);

    System.out.println("Explanation is field filled with given answer");

    Wrappers.choosingExperience(driver,"6 - 10");


    Wrappers.selectingSkills(driver,Arrays.asList("Java","TestNG","Selenium"));

    Wrappers.respect(driver,"Ms");

    Wrappers.selectDate(driver,5);

    Wrappers.setTime(driver);

    Thread.sleep(3000);

    driver.findElement(By.xpath("//span[contains(@class,'RveJvd') and text()='Submit']")).click();

    System.out.println("Submit button is clicked");

    WebElement successMsg=driver.findElement(By.className("vHW8K"));

    Assert.assertEquals(successMsg.getText(),"Thanks for your response, Automation Wizard!","Success message isn't displayed");

    System.out.println("Form filled and submitted successfully");
  
}





    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();
 
    }

}