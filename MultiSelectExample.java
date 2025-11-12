package Demo;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectExample {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/select-menu");
        Thread.sleep(2000);

        WebElement multiSelect = driver.findElement(By.id("cars"));
        Select select = new Select(multiSelect);

        
        Thread.sleep(2000);

        select.selectByIndex(0); 
        select.selectByValue("saab"); 
        select.selectByVisibleText("Audi");
        Thread.sleep(2000);

        
        List<WebElement> selectedOptions = select.getAllSelectedOptions();
        for (WebElement option : selectedOptions) {
            System.out.println(option.getText());
        }

        select.deselectByVisibleText("Audi");
        Thread.sleep(1000);

        select.deselectAll();
        Thread.sleep(1000);

        driver.quit();
    }
}
