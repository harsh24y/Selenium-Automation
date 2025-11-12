package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Samp {
	
	
	static void demo () {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		
        driver.quit();
		
	}
	
	static void xpath() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.get("https://www.amazon.in/");
	      Thread.sleep(3000); 
	      driver.findElement(By.xpath("// a[@ href='/deals?ref_=nav_cs_gb' and @class= 'nav-a  ']")).click();
	      Thread.sleep(5000);
	      driver.findElement(By.xpath("// span [ . = 'iQOO Neo 10 (Titanium Chrome, 12GB RAM, 256G…']")).click();
	      Thread.sleep(3000);
	      driver.quit();
		
	}
	
	static void siblings() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
      driver.findElement(By.xpath("//li[a[@id='nav-assist-skip-to-main-content']]/following-sibling::li[1]/a")).click();
      Thread.sleep(2000);

     
      driver.findElement(By.xpath("//li[a[@id='nav-assist-skip-to-main-content']]/following-sibling::li[a[@id='nav-assist-skip-to-buying-options']]/a")).click();
      Thread.sleep(2000);

    
      driver.findElement(By.xpath("//li[a[@id='nav-assist-skip-to-reviews']]/preceding-sibling::li[1]/a")).click();
      Thread.sleep(2000);

      
      driver.findElement(By.xpath("//li[a[@id='nav-assist-skip-to-reviews']]/preceding-sibling::li[a[@id='nav-assist-skip-to-main-content']]/a")).click();
      Thread.sleep(2000);
      driver.quit();
	}
	
	static void isEnables() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		 driver.get("https://www.instagram.com/accounts/login/?hl=en");
		 Thread.sleep(5000);  
	
		 WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
	
	     if (loginButton.isEnabled()) {
	         System.out.println("Login button is enabled.");
	     } else {
	         System.out.println("Login button is disabled.");
	     }
	     driver.quit();
	}
	
	static void sendkeys() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/");
	     WebElement checkBox = driver.findElement(By.xpath("//input [@ id = 'pollanswers-1' and @type='radio']"));
	     Thread.sleep(3000);
	     
	     if (checkBox.isSelected()) {
	    	 System.out.println("checkbox button is enabled.");
	     } else {
	    	 driver.findElement(By.xpath("//input [@ id = 'pollanswers-1' and @type='radio']")).click();
	         System.out.println("checkbox button is disabled! So I Enabled");
	     }
	     Thread.sleep(3000);
	     driver.quit();
	     
	}
	
	static void keyboardFunc() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	     driver.get("https://demowebshop.tricentis.com/");
	     
	     String titleText = driver.getTitle();  
	
	     WebElement searchBox = driver.findElement(By.id("small-searchterms"));
	     searchBox.clear();
	     searchBox.sendKeys(titleText);
	     Thread.sleep(2000);
	     searchBox.sendKeys(Keys.CONTROL + "a");
	     Thread.sleep(2000);
	     searchBox.sendKeys(Keys.CONTROL + "c");
	     Thread.sleep(2000);
	     searchBox.clear();
	     Thread.sleep(2000);
	     searchBox.sendKeys(Keys.CONTROL + "v");
	     Thread.sleep(2000);
	     driver.findElement(By.xpath("//input[@class='button-1 search-box-button']")).click();
	     Thread.sleep(5000);
	     driver.quit();
	}
	
	static void UserRegistration() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://automationexercise.com");
		
		    if (driver.getTitle().contains("Automation Exercise")) {
		        System.out.println("Home page is visible");
		    } else {
		        System.out.println("Home page is NOT visible");
		    }
		    
		    
		    driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
		
		    
		    WebElement signupText = driver.findElement(By.xpath("//h2[.='New User Signup!']"));
		    if (signupText.isDisplayed()) {
		        System.out.println("'New User Signup!' is visible");
		    }
		
		    
		    driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Harsha");
		    Thread.sleep(1000);
		    driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("harsha81367636@gmail.com");
		    Thread.sleep(1000);    
		    driver.findElement(By.xpath("//button[text()='Signup']")).click();
		    Thread.sleep(2000);
		    
		    
		    WebElement accountInfo = driver.findElement(By.xpath("//b[.='Enter Account Information']"));
		    if (accountInfo.isDisplayed()) {
		        System.out.println("'ENTER ACCOUNT INFORMATION' is visible");
		    }
		
		    
		    driver.findElement(By.id("id_gender1")).click();
		    Thread.sleep(1000);
		    driver.findElement(By.id("password")).sendKeys("Harsha@123");
		    Thread.sleep(1000); 
		    driver.findElement(By.id("days")).sendKeys("24");
		    Thread.sleep(1000); 
		    driver.findElement(By.id("months")).sendKeys("Apr");
		    Thread.sleep(1000); 
		    driver.findElement(By.id("years")).sendKeys("2002");
		    Thread.sleep(1000);       
		    driver.findElement(By.id("newsletter")).click();
		    Thread.sleep(1000);
		    
		    
		    driver.findElement(By.id("optin")).click();
		    Thread.sleep(2000);
		    
		    
		    driver.findElement(By.id("first_name")).sendKeys("Harsha");
		    Thread.sleep(1000);  
		    driver.findElement(By.id("last_name")).sendKeys("Y");
		    Thread.sleep(1000);  
		    driver.findElement(By.id("company")).sendKeys("Appydex");
		    Thread.sleep(1000);  
		    driver.findElement(By.id("address1")).sendKeys("13");
		    Thread.sleep(1000);  
		    driver.findElement(By.id("address2")).sendKeys("Laggere");
		    Thread.sleep(1000);  
		    driver.findElement(By.id("country")).sendKeys("India");
		    Thread.sleep(1000);  
		    driver.findElement(By.id("state")).sendKeys("Karnataka");
		    Thread.sleep(1000);  
		    driver.findElement(By.id("city")).sendKeys("Bangalore");
		    Thread.sleep(1000);  
		    driver.findElement(By.id("zipcode")).sendKeys("560058");
		    Thread.sleep(1000);  
		    driver.findElement(By.id("mobile_number")).sendKeys("9876543123");
		    Thread.sleep(2000);
		    
		    
		    driver.findElement(By.xpath("//button[.='Create Account']")).click();
		    Thread.sleep(2000);
		    
		    
		    WebElement accountCreated = driver.findElement(By.xpath("//b[text()='Account Created!']"));
		    if (accountCreated.isDisplayed()) {
		        System.out.println("'ACCOUNT CREATED!' is visible");
		    }
		
		   
		    driver.findElement(By.xpath("//a[.='Continue']")).click();
		
		    Thread.sleep(2000); 
		
		    
		    WebElement loggedInText = driver.findElement(By.xpath("//a[contains(text(),' Logged in as ')]"));
		    if (loggedInText.isDisplayed()) {
		        System.out.println("'Logged in as username' is visible");
		    }
		
		    
//		    driver.findElement(By.xpath("//a[.=' Delete Account']")).click();
//		    Thread.sleep(2000);
//		    
//		          
//		    driver.findElement(By.xpath("//a[. ='Continue']")).click();
//		    Thread.sleep(2000);
//			
//		    WebElement deletedText = driver.findElement(By.xpath("//b[. ='Account Deleted!']"));
//		    if (deletedText.isDisplayed()) {
//		        System.out.println("'ACCOUNT DELETED!' is visible");
//		    }
//		
//		     		      
		      driver.quit();
		      driver.close();
	}
	
	static void LoginUser() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com");
		
		if (driver.getTitle().contains("Automation Exercise")) {
	        System.out.println("Home page is visible");
	    } else {
	        System.out.println("Home page is NOT visible");
	    }
		
		driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
		Thread.sleep(2000);
		
		WebElement loginVisible = driver.findElement(By.xpath("//h2[.='Login to your account']"));
		if (loginVisible.isDisplayed()) {
	        System.out.println("Login to your account is visible");
	    } else {
	        System.out.println("Login to your account is NOT visible");
	    }
		
		    driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("harsha81367636@gmail.com");
		    Thread.sleep(1000);
		    driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Harsha@123");
		    Thread.sleep(2000);
		    
		    
		    driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
		    Thread.sleep(2000);

		    
		    WebElement loggedInAs = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
		    if (loggedInAs.isDisplayed()) {
		        System.out.println("'Logged in as username' is visible");
		    } else {
		        System.out.println("'Logged in as username' is NOT visible");
		    }

		    driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]")).click();
		    Thread.sleep(2000);

		   
		    WebElement deletedMsg = driver.findElement(By.xpath("//b[.='Account Deleted!']"));
		    if (deletedMsg.isDisplayed()) {
		        System.out.println("'ACCOUNT DELETED!' is visible");
		    } else {
		        System.out.println("'ACCOUNT DELETED!' is NOT visible");
		    }
		    
		    driver.quit();
		
	}
	
	
	
	static void LoginUserWithIncorrectCredentials() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com");

		if (driver.getTitle().contains("Automation Exercise")) {
			System.out.println("Home page is visible");
		} else {
			System.out.println("Home page is NOT visible");
		}

		driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
		Thread.sleep(2000);

		WebElement loginVisible = driver.findElement(By.xpath("//h2[.='Login to your account']"));
		if (loginVisible.isDisplayed()) {
			System.out.println("'Login to your account' is visible");
		}

		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("yuyhb@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("uyf8");
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
		Thread.sleep(2000);

		WebElement errorMsg = driver.findElement(By.xpath("//p[.='Your email or password is incorrect!']"));
		if (errorMsg.isDisplayed()) {
			System.out.println("'Your email or password is incorrect!' is visible");
		} else {
			System.out.println("Error message NOT visible");
		}

		driver.quit();
	}

	
	static void LogoutUser() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com");

		if (driver.getTitle().contains("Automation Exercise")) {
			System.out.println("Home page is visible");
		}

		driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
		Thread.sleep(2000);

		WebElement loginVisible = driver.findElement(By.xpath("//h2[.='Login to your account']"));
		if (loginVisible.isDisplayed()) {
			System.out.println("'Login to your account' is visible");
		}

		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("harsha81367636@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("Harsha@123");
		Thread.sleep(1000);

		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
		Thread.sleep(2000);

		WebElement loggedInAs = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
		if (loggedInAs.isDisplayed()) {
			System.out.println("'Logged in as username' is visible");
		}

		driver.findElement(By.xpath("//a[contains(text(),'Logout')]")).click();
		Thread.sleep(2000);

		if (driver.getCurrentUrl().contains("login")) {
			System.out.println("User is navigated to login page successfully");
		} else {
			System.out.println("User is NOT navigated to login page");
		}

		driver.quit();
	}

	
	static void RegisterUserWithExistingEmail() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com");

		if (driver.getTitle().contains("Automation Exercise")) {
			System.out.println("Home page is visible");
		}

		driver.findElement(By.xpath("//a[contains(text(),'Signup / Login')]")).click();
		Thread.sleep(2000);

		WebElement newUserSignup = driver.findElement(By.xpath("//h2[.='New User Signup!']"));
		if (newUserSignup.isDisplayed()) {
			System.out.println("'New User Signup!' is visible");
		}

		driver.findElement(By.xpath("//input[@data-qa='signup-name']")).sendKeys("Harsha");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("harsha81367636@gmail.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
		Thread.sleep(2000);

		WebElement errorMsg = driver.findElement(By.xpath("//p[.='Email Address already exist!']"));
		if (errorMsg.isDisplayed()) {
			System.out.println("'Email Address already exist!' is visible");
		} else {
			System.out.println("Error message NOT visible");
		}

		driver.quit();
	}

	
	static void ContactUsForm() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://automationexercise.com");

		if (driver.getTitle().contains("Automation Exercise")) {
			System.out.println("Home page is visible");
		}

		driver.findElement(By.xpath("//a[contains(text(),'Contact us')]")).click();
		Thread.sleep(2000);

		WebElement getInTouch = driver.findElement(By.xpath("//h2[.='Get In Touch']"));
		if (getInTouch.isDisplayed()) {
			System.out.println("'GET IN TOUCH' is visible");
		}

		driver.findElement(By.xpath("//input[@data-qa='name']")).sendKeys("Harsha");
		driver.findElement(By.xpath("//input[@data-qa='email']")).sendKeys("harsha81367636@gmail.com");
		driver.findElement(By.xpath("//input[@data-qa='subject']")).sendKeys("Testing ");
		driver.findElement(By.xpath("//textarea[@data-qa='message']")).sendKeys("This is test message 7268");
		Thread.sleep(2000);

		
		driver.findElement(By.name("upload_file")).sendKeys("C:\\Users\\Harsha\\OneDrive\\Documents\\Harsha_QA_resume.pdf");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[@data-qa='submit-button']")).click();
		Thread.sleep(2000);

		
		driver.switchTo().alert().accept();
		Thread.sleep(2000);

		WebElement successMsg = driver.findElement(By.xpath("//div[@class='status alert alert-success']"));
		if (successMsg.isDisplayed()) {
			System.out.println("'Success! Your details have been submitted successfully.' is visible");
		}

		driver.findElement(By.xpath("//a[contains(text(),'Home')]")).click();
		Thread.sleep(2000);

		if (driver.getTitle().contains("Automation Exercise")) {
			System.out.println("Landed back to home page successfully");
		}

		driver.quit();
	}
	
	
	 static void FileUploadDownload() throws InterruptedException {
	        
	       
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        
	        driver.get("https://practice.expandtesting.com/upload");
	        Thread.sleep(2000);

	        
	        WebElement chooseFile = driver.findElement(By.id("fileInput"));
	        chooseFile.sendKeys("C:\\Users\\Harsha\\OneDrive\\Documents\\Harsha_QA_resume.pdf");
	        Thread.sleep(2000);

	        
	        driver.findElement(By.id("fileSubmit")).click();
	        Thread.sleep(2000);

	       
	        driver.get("https://practice.expandtesting.com/download");
	        Thread.sleep(2000);

	       
	        WebElement downloadFile = driver.findElement(By.xpath("//a[contains(text(),'1762168237872_Harsha_QA_resume.pdf.txt')]"));
	        downloadFile.click();
	        
	        Thread.sleep(5000); 

	       
	        driver.quit();
	    }
	
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

//		demo();
//		isEnables();
//		sendkeys();
//		keyboardFunc();
//		UserRegistration();
//		xpath();
//		siblings();
//		LoginUser(); 
//		LoginUserWithIncorrectCredentials();
//		LogoutUser();
//		RegisterUserWithExistingEmail();
	    ContactUsForm();
//		FileUploadDownload();

	}

}

