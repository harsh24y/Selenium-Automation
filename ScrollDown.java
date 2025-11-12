package Demo;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDown {
	 public static void main(String[] args) throws InterruptedException {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://demoqa.com/automation-practice-form");

	        JavascriptExecutor js = (JavascriptExecutor) driver;

	       
	        for (int i = 0; i < 5; i++) {
	            js.executeScript("window.scrollBy(0,500)");
	            Thread.sleep(1000); 
	        }

	        driver.close();
	    }

}
