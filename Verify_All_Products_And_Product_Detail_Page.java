package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_All_Products_And_Product_Detail_Page {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://automationexercise.com");

        
        String homePageTitle = driver.getTitle();
        if (homePageTitle.contains("Automation Exercise")) {
            System.out.println(" Home page is visible successfully");
        } else {
            System.out.println(" Home page not visible!");
        }

      
        WebElement productsButton = driver.findElement(By.xpath("//a[@href='/products']"));
        productsButton.click();
        Thread.sleep(3000);

       
        String productsPageUrl = driver.getCurrentUrl();
        if (productsPageUrl.contains("products")) {
            System.out.println(" Navigated to ALL PRODUCTS page successfully");
        } else {
            System.out.println(" Failed to navigate to ALL PRODUCTS page");
        }

          
        WebElement firstViewProduct = driver.findElement(By.xpath("(//a[@ href='/product_details/1' and @style='color: brown;'])"));
        firstViewProduct.click();
        Thread.sleep(3000);

        
        boolean nameVisible = driver.findElement(By.xpath("//div[@class='product-information']/h2")).isDisplayed();
        boolean categoryVisible = driver.findElement(By.xpath("//p[b[text()='Category:']]")).isDisplayed();
        boolean priceVisible = driver.findElement(By.xpath("//div[@class='product-information']//span//span")).isDisplayed();
        boolean availabilityVisible = driver.findElement(By.xpath("//p[b[text()='Availability:']]")).isDisplayed();
        boolean conditionVisible = driver.findElement(By.xpath("//p[b[text()='Condition:']]")).isDisplayed();
        boolean brandVisible = driver.findElement(By.xpath("//p[b[text()='Brand:']]")).isDisplayed();

        if (nameVisible && categoryVisible && priceVisible && availabilityVisible && conditionVisible && brandVisible) {
            System.out.println(" All product details are visible successfully");
        } else {
            System.out.println(" product details are missing!");
        }

        driver.quit();
    }
}
