package Demo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ImplicitWait {

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']/div[3]/div[1]/div[2]/div[1]")).click();
        driver.findElement(By.xpath("//span[.='Shopping cart']")).click();

        List<WebElement> alldd = driver.findElements(By.xpath("//select//option"));

        for (int i = 0; i < alldd.size() - 1; i++) {
            String sjen = alldd.get(i).getText();
            System.out.println(sjen);
        }
    }
}
