package demo;
import java.net.MalformedURLException;

// import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import java.util.logging.Level;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class App {
    public void getGreeting() throws InterruptedException, MalformedURLException {
            ChromeDriver driver;

        System.out.println("Hello Autmation Wizards!");

      System.out.println(System.currentTimeMillis());

 LocalDate currentDate=LocalDate.now();

 LocalDate actualDate=currentDate.minusDays(7);

 DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd/MM/YYYY");

 String formatedDate=actualDate.format(formatter);
 System.out.println(actualDate);

 System.out.println(formatedDate);
                 
    
    }

    public static void main(String[] args) throws InterruptedException, MalformedURLException {
        new App().getGreeting();
    }
}
