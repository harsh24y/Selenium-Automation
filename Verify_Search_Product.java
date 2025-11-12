package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Search_Product {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

       
        driver.get("https://automationexercise.com");


        WebElement productsButton = driver.findElement(By.xpath("//a[@href='/products']"));
        productsButton.click();
        Thread.sleep(3000);
      
        String productsPageUrl = driver.getCurrentUrl();
        if (productsPageUrl.contains("products")) {
            System.out.println(" Navigated to ALL PRODUCTS page successfully");
        } else {
            System.out.println(" Failed to navigate to ALL PRODUCTS page");
        }

     
        WebElement searchInput = driver.findElement(By.xpath("//input[@id='search_product']"));
        searchInput.sendKeys("Tshirt");
        WebElement searchButton = driver.findElement(By.xpath("//button[@id='submit_search']"));
        searchButton.click();
        Thread.sleep(3000);

      
        WebElement searchedProductsHeader = driver.findElement(By.xpath("//h2[text()='Searched Products']"));
        if (searchedProductsHeader.isDisplayed()) {
            System.out.println(" 'SEARCHED PRODUCTS' section is visible");
        } else {
            System.out.println(" 'SEARCHED PRODUCTS' section not visible");
        }
        
        WebElement productsList = driver.findElement(By.xpath("//div[@class='features_items']"));
        if (productsList.isDisplayed()) {
            System.out.println(" Products related to search are visible.");
        } else {
            System.out.println(" Products related to search are not visible.");
        }

  
       

        driver.quit();
    }
}
