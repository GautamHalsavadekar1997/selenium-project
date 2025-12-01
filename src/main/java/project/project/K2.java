package project.project;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions; // ✅ add



import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.asm.Advice.OffsetMapping.Target.AbstractReadOnlyAdapter;

public class K2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
	
			
		driver.get("http://bpmentsitapp.jio.com:8080/Runtime/Runtime/Form/CAFHome/?");
		System.out.print("CAF URL is open successfully");
		
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		 // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		
		try {
			Thread.sleep(5000);
			WebElement cickable = driver.findElement(By.xpath("//img[@id='997a2f24-b04a-a18e-7b21-53152d76b81d_c87fa93a-c5e2-4aea-8741-ef395860eb80_Picture']"));
			cickable.click();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
	        WebElement iframe = driver.findElement(By.className("runtime-popup"));
	        driver.switchTo().frame(iframe);
	        } catch (Exception e) {
	        	
	        }
		
		Thread.sleep(5000);
	    driver.findElement(By.xpath("//label[@class='input-control radio']//span[@class='input-control-img']")).click();
	  
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("//div[@id='c3d889fd-f89c-54b3-e438-6a6176ee8dc0_186d67c8-93c9-d47a-771a-77eb0e568e82']//a[contains(@class,'styling-font')]")).click();
	    WebElement dropdown = driver.findElement(By.xpath("//li[contains(@title,'ORN')]//a[contains(@href,'javascript:;')]//span[contains(text(),'ORN')]"));
	    dropdown.click();
	             
	    WebElement search = driver.findElement(By.xpath("//input[@id='c3d889fd-f89c-54b3-e438-6a6176ee8dc0_1834874e-56c9-4a69-f688-c44fa3e1fbad']"));
	    search.sendKeys("NO00000BG9TZ");
	                   
	    driver.findElement(By.xpath("//img[@id='c3d889fd-f89c-54b3-e438-6a6176ee8dc0_2a4ff02a-4cb7-8c69-5e44-66f99a1c167e_Picture']")).click();
	                   
	    driver.switchTo().defaultContent();
	    driver.findElement(By.xpath("//*[@id=\"ee57fd1a-b18d-4232-ae89-004cdd62605a_06284b0c-2b59-449c-b125-a61423727b72_01160119-2ee3-4cdc-822f-38fc0ca45936_cad95853-9253-4146-bbca-1047a334ee79\"]/div[3]/div[2]/div/div/table/tbody/tr/td[2]/div/div/span/a")).click();
	           
	           
	     try {
	   	        WebElement iframe = driver.findElement(By.className("runtime-popup"));
	   	        driver.switchTo().frame(iframe);
	   	        } catch (Exception e) {
	   	        	
	   	     }
	           
	           Thread.sleep(2000);
	           driver.findElement(By.xpath("//*[@id=\"91f84d07-5653-1864-10c9-f71f436c8b6d\"]/div[1]/label/span[1]")).click();
	           
	           Thread.sleep(2000);
	           driver.findElement(By.xpath("//*[@id=\"91f84d07-5653-1864-10c9-f71f436c8b6d\"]/div[2]/label/span[1]")).click();
	           
	           Thread.sleep(2000);
	           
	           driver.findElement(By.xpath("//*[@id=\"7fdbcf0d-998c-7fcd-9618-851115b95d32_864c2f4a-1489-48d0-8f15-fb0fb3ee7b5f_Picture\"]")).click();
          
	           System.out.println("KAF is approved sucessfully!");
	          
	           driver.quit();

	}
	}




