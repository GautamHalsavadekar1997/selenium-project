package day1;

import java.io.File;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fileUpload {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 
		 WebDriver driver = new ChromeDriver();

	      // adding implicit wait of 15 secs
	      driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);

	      // Opening the webpage where we will upload a file
	      driver.get("https://www.tutorialspoint.com/selenium/practice/upload-download.php");

	      // identify element with xpath for file upload
	      WebElement m = driver.findElement(By.xpath("//*[@id='uploadFile']"));

	      // getting file path to be uploaded
	      File f = new File("C:\\Users\\Gautam.H\\OneDrive - Reliance Corporate IT Park Limited\\Pictures");
	      System.out.println("Getting the file path to be uploaded: " + f.getAbsolutePath());

	      // uploading file with path of file uploaded
	      m.sendKeys(f.getAbsolutePath());

	      // check if file uploaded successfully
	      if (m.getAttribute("value").equalsIgnoreCase("C:\\Users\\Gautam.H\\OneDrive - Reliance Corporate IT Park Limited\\Pictures")) {
	         System.out.println("File uploaded successfully ");
	      } else {
	         System.out.println("File uploaded unsuccessfully ");
	      }

	      // Closing browser
	     // driver.quit();
	}

}
