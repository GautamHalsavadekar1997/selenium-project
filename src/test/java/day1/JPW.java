package day1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JPW {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://jpw-sit.jio.com/v1/?root=SplashScreen&version=2.0.6&deviceId=2090006080728889&isFirstTimeLaunch=true0682052810");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS );
		
		//driver.findElement(By.id("username")).sendKeys("0682052810");
	   // driver.findElement(By.id("password")).sendKeys("Gautam@1997");
		//driver.findElement(By.xpath("//div[normalize-space()='Login']")).click();
		
		driver.findElement(By.xpath("//div[normalize-space()='Mobile OTP']")).click();
		driver.findElement(By.id("mob_no")).sendKeys("7709626394");
		driver.findElement(By.xpath("//div[normalize-space()='Get OTP']")).click();
	driver.findElement(By.id("otp-undefined-code-block-0")).sendKeys("1");
		driver.findElement(By.id("otp-undefined-code-block-1")).sendKeys("1");
		driver.findElement(By.id("otp-undefined-code-block-2")).sendKeys("1");
		driver.findElement(By.id("otp-undefined-code-block-3")).sendKeys("1");
		driver.findElement(By.id("otp-undefined-code-block-4")).sendKeys("1");
		driver.findElement(By.id("otp-undefined-code-block-5")).sendKeys("1");
		
		driver.findElement(By.xpath("//div[normalize-space()='Verify OTP']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/section/section/div/div/div/div/div[2]/div[2]/div/button[1]/div")).click();
		
		driver.findElement(By.xpath("//div[@id='0']//div[2]//div[1]")).click();
		//driver.findElement(By.xpath("//div[contains(text(),'Accept')]")).click();
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//div[@id='1']//div[2]//div[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[contains(text(),'Add Associate')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//tbody/tr[1]/td[1]/div[1]/div[1]/label[1]/span[2]")).click();
		driver.findElement(By.xpath("//div[normalize-space()='Proceed']")).click();
		driver.findElement(By.xpath("//div[normalize-space()='Assign']")).click();
		driver.findElement(By.xpath("//div[contains(text(),'Begin Journey')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[normalize-space()='Reached']")).click();
		driver.findElement(By.xpath("//div[normalize-space()='No']")).click();
		driver.findElement(By.xpath("//div[@class='d-flex justify-content-space-between bg-white']")).click();
		
	}

}
