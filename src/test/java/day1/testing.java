package day1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class testing {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://jpw-sit.jio.com/v1/OIDLOGIN");
		
		driver.manage().timeouts().implicitlyWait(5,TimeUnit.SECONDS);
		
		driver.findElement(By.id("btn_return")).click();
		driver.findElement(By.id("mob_no")).sendKeys("7709626394");
		driver.findElement(By.xpath("//div[normalize-space()='Get OTP']")).click();
		
	
		
		driver.findElement(By.xpath("//*[@id=\"otp\"]")).sendKeys("111111");
		

	}

}
