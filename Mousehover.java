package Demo;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Mousehover {

    public static void main(String[] args) throws InterruptedException {

       

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        
        driver.get("https://www.synovus.com/");

     
        Actions actions = new Actions(driver);
        WebElement personalMenu = driver.findElement(By.xpath("//a[contains(text(),'Personal')]"));

        actions.moveToElement(personalMenu).perform();
          
        Thread.sleep(2000);
        

        driver.quit();
    }
}
