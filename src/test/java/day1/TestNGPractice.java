package day1;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class TestNGPractice {
    @Test
	public void openurl() {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		String pageTitle=  driver.getTitle();
		System.out.println("url is open");
		System.out.println("Title of the page: " +pageTitle);
		
	}
    @BeforeMethod
    public void checkTitle() {
        String expected = "Google";
        String actual = "Google";
        Assert.assertEquals(actual, expected);
    }

  }


