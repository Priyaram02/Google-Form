package demo.wrappers;
import java.util.List;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Wrappers {
    /*
     * Write your selenium wrappers here


     */

    public static void enterText(ChromeDriver driver, WebElement inputfield, String text){

         WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));


    // driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");


    // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@class='whsOnd zHQkBf'])[1]")));

    WebElement inputArea=wait.until(ExpectedConditions.visibilityOf(inputfield));

    inputArea.clear();

    inputArea.sendKeys(text);

    }

    public static void choosingExperience(ChromeDriver driver,String answer){

     WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));


    // WebElement option=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='nWQGrd zwllIb']//span[1][contains(text(),'"+answer+"')]/preceding::div[@role='radio'][1]")));

    List<WebElement> alloptions=wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='nWQGrd zwllIb']")));

    for(WebElement option: alloptions){

        WebElement target=option.findElement(By.xpath(".//span[1]"));

        if(target.getText().contains(answer)){

            target.findElement(By.xpath("./preceding::div[@role='radio'][1]")).click();

            System.out.println("Experience is chosen as "+target.getText());


        }
    }

    // option.click();

    
}

public static void selectingSkills(ChromeDriver driver,List<String> choice){

         WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));

         List<WebElement> alloptions= wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='Y6Myld']//span[1]")));

         for(WebElement option : alloptions){

            // System.out.println(option.getText());
            for(String a: choice) {
                if(option.getText().equals(a)){
                     
                                WebElement target=option.findElement(By.xpath("./preceding::div[@role='checkbox'][1]"));
                                target.click();
                                System.out.println(option.getText()+" is selected in  Skill");

                                break;

                }
            }
         }
}

public static void respect(ChromeDriver driver,String address) throws  InterruptedException{

         WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));

    wait.until(ExpectedConditions.presenceOfElementLocated(By.className("e2CuFe"))).click();

    List<WebElement> alloptions=wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("(//div[@class='OA0qNb ncFHed QXL7Te'])[1]/div[position() >2 ]")));

    for(WebElement option: alloptions){
        
        WebElement target=option.findElement(By.tagName("span"));
        if(target.getText().contains(address)){
           option.click();
            System.out.println(target.getText()+" is selcted to  address");
           Thread.sleep(2000);
           break;
        }
    }
}

  public static void selectDate(ChromeDriver driver, int day){

  WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));

  LocalDate currentdate=LocalDate.now();

  LocalDate actualDate=currentdate.minusDays(day);

  DateTimeFormatter pattern=DateTimeFormatter.ofPattern("dd/MM/yyyy");

  String formattedDate=actualDate.format(pattern);

  WebElement date=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='Xb9hP']/input[@type='date']")));

  date.sendKeys(formattedDate);

  System.out.println("date is entered as "+ formattedDate);

  }

  public static void setTime(ChromeDriver driver){

    LocalDateTime currentTime=LocalDateTime.now();

    int currentHour= currentTime.getHour();

    int currentMinute= currentTime.getMinute();

    WebElement hour=driver.findElement(By.xpath("//div[@class='Xb9hP']/input[@aria-label='Hour']"));

    hour.sendKeys(Integer.toString(currentHour));

    WebElement minute= driver.findElement(By.xpath("//div[@class='Xb9hP']/input[@aria-label='Minute']"));

    minute.sendKeys(Integer.toString(currentMinute));

    System.out.println("current time is entered Hour: "+currentHour+" and Minute: "+ currentMinute);

  }

}
