package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SelectDropDown {
    public static void main(String[] args) {
     
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
           
            driver.get("https://demowebshop.tricentis.com/");

          
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

           
            WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//input[@value='Add to cart'])[3]") 
            ));
            addToCartButton.click();

            
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[.='Shopping cart']"))).click();

          
            WebElement countryDropdown = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("CountryId")));

           
            Select sc = new Select(countryDropdown);

           
            sc.selectByValue("87"); 

        
            System.out.println("Is multiple select: " + sc.isMultiple());

        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        } finally {
          
            driver.quit();
        }
    }
}
