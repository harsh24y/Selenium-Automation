package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class YtSearch {
    public static void main(String[] args) throws InterruptedException {

      
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

       
        driver.get("https://www.youtube.com/");
        Thread.sleep(2000);

        
        WebElement searchBox = driver.findElement(By.xpath("//input[@class='ytSearchboxComponentInput yt-searchbox-input title']"));

        searchBox.sendKeys("Innunu Bekagide");
        searchBox.sendKeys(Keys.ENTER);  

        Thread.sleep(3000); 

      
        WebElement firstVideo = driver.findElement(By.xpath("(//a[@id='video-title'])[1]"));
        firstVideo.click();

        
    }
}
