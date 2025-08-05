package day1;

import java.nio.file.Paths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BscTool {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
	WebDriver driver = new ChromeDriver();
	
	    driver.get("http://10.144.96.236:8081/#/bulk-sr?module=BULK_SR_CREATION");
	    
	    driver.manage().window().maximize();
	    
	    
	    driver.findElement(By.id("loginUserName")).sendKeys("Gautam.H");
		driver.findElement(By.id("loginPassword")).sendKeys("Sush@2000");
		driver.findElement(By.xpath("//*[@id=\"login-form\"]/div[3]/button/span[1]")).click();
		
		//Thread.sleep(2000);
		// WebElement clicabe=  driver.findElement(By.id("fileUpload"));
		// clicabe.click();
		
		 //  WebElement uploadInput = driver.findElement(By.id("myFile"));
		 //  String filePath = Paths.get("\"C:\\Users\\Gautam.H\\Downloads\\BulkSrCreation.csv\"").toString();
		  // uploadInput.sendKeys(filePath);
		
		 try {
	            // Wait for the page to load (replace with WebDriverWait if needed)
	            Thread.sleep(5000);

	            // Locate the file upload input (update the selector!)
	            WebElement fileInput = driver.findElement(By.id("fileUpload"));

	            // Build file path to upload
	            String filePath = Paths.get("C:\\Users\\Gautam.H\\Downloads\\BulkSrCreation.csv").toString();

	            // Upload the file
	            fileInput.sendKeys(filePath);

	            System.out.println("✅ File uploaded successfully.");

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            // driver.quit(); // Optional
	        }
	
			Thread.sleep(2000);
			driver.findElement(By.xpath("/html/body/app-root/div/app-bulksr-home/div/app-bulksr-form-upload/div/div/div[2]/form/div[3]/button[1]")).click();
		
		}
	}


