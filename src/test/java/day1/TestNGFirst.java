package day1;

import java.nio.file.Paths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGFirst {
	
	WebDriver driver =new ChromeDriver();
	
	@Test
	public void openURL() {
		driver.get("http://10.144.96.236:8081/#/bulk-sr?module=BULK_SR_CREATION");
        System.out.println("✅ TestNG is running successfully!");
        
      driver.manage().window().maximize();
      System.out.println(" maximize the window\n");
      
     }
	@Test
	public void userLogin() {
	    driver.findElement(By.id("loginUserName")).sendKeys("Gautam.H");
		driver.findElement(By.id("loginPassword")).sendKeys("Susmita@2000");
		driver.findElement(By.xpath("//*[@id=\"login-form\"]/div[3]/button/span[1]")).click();
		System.out.println("User is login sussefully!");
	}
	
	@Test
	  public void uploadFile() throws InterruptedException {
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


