package day1;

import java.time.Duration;

import javax.swing.text.Element;

import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JioAssist {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		  WebDriver driver = new ChromeDriver();
		  
		  driver.get("https://jioassist.mobility.sit.jio.com/login");
		  driver.manage().window().maximize();
		  
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		  
	
		  WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	        usernameField.sendKeys("Gautam.H");
	 
	        // Wait for password field and enter the password
	        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
	        passwordField.sendKeys("Sush@2000");
	 
		  
		 try {
			  Thread.sleep(3000);
	
			 WebElement clicabe=  driver.findElement(By.xpath("//input[@value='Login']"));
			 clicabe.click();
		} catch (Exception e) {
		}
			
		 WebElement Agree = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[aria-label='button']")));
		 Agree.click();
			
		 
		 WebElement search_box = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search']")));
		 search_box.click();
		
		 
		WebElement search_box1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search JioAssist']")));
		search_box1.sendKeys("716180040978");
		 
		 WebElement search_box2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Search customer number')]")));
		 search_box2.click();
		 
		 Thread.sleep(3000);
	
		WebElement element= driver.findElement(By.xpath("//*[text()='Interactions']"));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
         js.executeScript("arguments[0].scrollIntoView();", element);
         
         driver.findElement(By.xpath("//*[text()='Interactions']")).click();

		Thread.sleep(3000);
	      driver.findElement(By.xpath("//div[contains(text(),'Create new')]")).click();
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//*[@id=\"30\"]/div/div[2]/div/div[1]/div/div/div[2]/button/div")).click();
	      Thread.sleep(2000);
	      
	      WebElement search_box3 = driver.findElement(By.xpath("//*[@id=\"main-content\"]/div[2]/section/div[2]/div/div[1]/div/div[1]/div/input"));
	      search_box3.sendKeys("C1213");
	      Thread.sleep(5000);
	      driver.findElement(By.xpath("//input[@placeholder='Select Appointment Date']")).click();
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//div[normalize-space()='Jul 30, 2025; 18:00']")).click();
	      driver.findElement(By.xpath("//div[contains(text(),'Submit')]")).click();
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//div[contains(text(),'Save')]")).click();
		}}
		
 
		  
	


