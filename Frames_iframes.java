package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames_iframes {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://ui.vision/demo/webtest/frames/");
        Thread.sleep(2000);

        driver.switchTo().frame(0);
    
        WebElement input1 = driver.findElement(By.xpath("//input[@type='text']"));
        input1.sendKeys("1!");
        driver.switchTo().defaultContent(); 

        driver.switchTo().frame(1);
       
        WebElement input2 = driver.findElement(By.xpath("//input[@type='text']"));
        input2.sendKeys("H!");
        driver.switchTo().defaultContent();


        driver.switchTo().frame(2);
      

        WebElement input3 = driver.findElement(By.xpath("//input[@type='text']"));
        input3.sendKeys("Hello ");
      driver.switchTo().frame(0);
      driver.findElement(By.xpath("//html[@class='HB1eCd-UMrnmb PHOcVb']")).click();
      
      WebElement select = driver.findElement(By.id("i9"));
      select.click();
      select.isSelected();
      //
      

        driver.switchTo().defaultContent();


        
        driver.switchTo().frame(3);
      

        WebElement input4 = driver.findElement(By.xpath("//input[@type='text']"));
        input4.sendKeys("Hello ");
    

        driver.switchTo().defaultContent();


        driver.switchTo().frame(4);
        

        WebElement input5 = driver.findElement(By.xpath("//input[@type='text']"));
        input5.sendKeys("Hello !");
       

        driver.switchTo().defaultContent();


        Thread.sleep(5000);
        //driver.quit();
    }
}

