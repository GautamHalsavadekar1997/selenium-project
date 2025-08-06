package project.project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
  //  {
    //    System.out.println( "Hello World!" );
   // }
    	
    	WebDriver driver= new ChromeDriver();
    	
    	driver.get("https://www.google.co.in/");
    	
    	Actions action = new Actions(driver);
    	
    	WebElement element = driver.findElement(By.name("q"));
    	
    	action.contextClick(element).build().perform();
    	
    	
}
}