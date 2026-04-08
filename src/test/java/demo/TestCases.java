package demo;
import java.util.List;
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

    WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));


    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

    

   try{wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@class='whsOnd zHQkBf'])[1]")));

   } catch(Exception e){
    System.out.println(e.getMessage());
   }
    driver.findElement(By.xpath("(//input[@class='whsOnd zHQkBf'])[1]")).sendKeys("Crio Learner");



    WebElement field2= driver.findElement(By.xpath("//textarea[@class='KHxj8b tL9Q4c']"));

    field2.sendKeys("I want to be the best QA Engineer!"+System.currentTimeMillis()/1000);

    driver.findElement(By.xpath("//div[@id='i16']")).click();

    List<WebElement> options=driver.findElements(By.className("eBFwI"));

    for(int i=0; i<options.size(); i++){

        if(!options.get(i).findElement(By.tagName("span")).getText().equals("Springboot")){
            options.get(i).click();
        }
    }

        driver.findElement(By.className("e2CuFe")).click();

                // Thread.sleep(1000);


        // List<WebElement> res=driver.findElements(By.xpath("(//div[@class='ry3kXd'])[1]//span"));


// WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(12));
List<WebElement> res=null;
try{res=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='OA0qNb ncFHed QXL7Te']//span")));
}catch(Exception e){
    System.out.println(e.getMessage());
}
for(int i=0; i<res.size(); i++){


  WebElement a1=wait.until(ExpectedConditions.visibilityOf(res.get(i)));
    if(a1.getText().equals("Mr")){
        a1.click();
        break;
    }
}
        // Thread.sleep(3000);
    

 driver.findElement(By.xpath("//input[@type='date']")).sendKeys("02-04-2026");

 List<WebElement> time=driver.findElements(By.xpath("//input[@type='text' and @aria-label='Minute' or @aria-label='Hour']"));


for(int i=0; i<time.size(); i++){
    if(i==0){
        time.get(0).sendKeys("07");
    }else{
        time.get(1).sendKeys("30");
    }
}

wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(@class,'RveJvd') and text()='Submit']"))).click();


WebElement successMsg=wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("vHW8K")));

Assert.assertEquals(successMsg.getText(),"Thanks for your response, Automation Wizard!","Success message isn't displayed");

System.out.println(successMsg.getText());

Thread.sleep(3000);


}





    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();
 
    }

}