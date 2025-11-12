package Demo;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("small-searchterms")));
        searchBox.sendKeys("laptop");

        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[value='Search']")));
        searchButton.click();

        wait.until(ExpectedConditions.titleContains("Search"));
        wait.until(ExpectedConditions.urlContains("search"));

        WebElement product = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".product-item")));
        System.out.println("First product: " + product.getText());

        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector(".page-title"), "Search"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loading")));

        driver.get("https://the-internet.herokuapp.com/checkboxes");
        WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//input[@type='checkbox'])[1]")));
        checkbox.click();
        wait.until(ExpectedConditions.elementToBeSelected(checkbox));

        ((ChromeDriver) driver).executeScript("window.open('https://example.com', '_blank');");
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        driver.get("https://www.w3schools.com/html/html_iframe.asp");
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[contains(@src, 'default.asp')]")));
        System.out.println("Switched to frame successfully");
        driver.switchTo().defaultContent();

        ((ChromeDriver) driver).executeScript("alert('Demo Alert');");
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        System.out.println("All explicit waits executed successfully");
        driver.quit();
    }
}
