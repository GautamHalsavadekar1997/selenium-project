package day1;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class screenshots {

	private static final String FileUtils = null;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 WebDriver driver = new ChromeDriver();
		 
		 driver.get("https://demo.opencart.com/");
		 
		 File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 
		 try {
	            FileUtils.copyFile(scrFile, new File("screenshot.png"));
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        // Close the browser
	        driver.quit();
		 
		 
	}

}
