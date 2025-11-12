package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verify_Test_Cases_Page {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com");

        String homePageTitle = driver.getTitle();
        if (homePageTitle.contains("Automation Exercise")) {
            System.out.println("Home page is visible successfully");
        } else {
            System.out.println("Home page not visible!");
        }

        driver.findElement(By.linkText("Test Cases")).click();
        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("test_cases")) {
            System.out.println("Navigated to Test Cases page successfully");
        } else {
            System.out.println("Failed to navigate to Test Cases page");
        }
        Thread.sleep(2000);
        driver.quit();
    }
}
