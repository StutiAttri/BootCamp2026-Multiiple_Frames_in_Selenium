package mutiFrames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import utility.Helper;
import library.Reusability;

public class MultiFrames {
public WebDriver driver;
	
	@Test
	public void Frames() throws Exception {
		driver= Helper.startBrowser("Chrome");
		driver.navigate().to("file:///C:/Multiple%20Frames/IFrames.html");
		
		int framesNumber = driver.findElements(By.tagName("iframe")).size();
		System.out.println("Number of Frames: "+ framesNumber);
		
 
		driver.switchTo().frame("EasyCalculation");
		driver.get("https://www.login.hiox.com/login?referrer=easycalculation.com");
		driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("9740673180");
		driver.findElement(By.id("password")).sendKeys("raghuBN@123");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Reusability.capturedScreenShot(driver, "1. Launch Application");
        
        driver.navigate().to("file:///C:/Multiple%20Frames/IFrames.html");
        Thread.sleep(5000);
        driver.findElement(By.xpath("/html/body/a")).click();
        
        driver.navigate().to("https://www.selenium.dev/");
        driver.findElement(By.xpath("//*[@id=\"main_navbar\"]ul/li[3]/a/span")).click();
        Thread.sleep(5000);
        driver.navigate().to("file:///C:/Multiple%20Frames/IFrames.html");
        
        driver.switchTo().frame("Swag Labs");
        driver.navigate().to("https://saucelabs.com/");
        driver.findElement(By.xpath("//*[@id=\"main_navbar\"]ul/li[3]/a/span")).click();
        Thread.sleep(5000);
   
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@id='login-button']")).click();
        Reusability.capturedScreenShot(driver, "3. Close Application");
        driver.quit();
        
        
        
        
        
		
		
}}
