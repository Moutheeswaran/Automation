package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssert1 {
@Test
	public void login() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.linkText("Log in")).click();
	
	SoftAssert sa = new SoftAssert();
	boolean status = driver.findElement(By.xpath("//input[@value='Log in']")).isDisplayed();
	sa.assertEquals(status, false, "Login Page Not Displayed");
	Reporter.log("Login Page Displayed",true);
	
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys("virat18rcb@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("virat@rcb");
	driver.findElement(By.xpath("//input[@value='Log in']")).click();
	
	Assert.assertEquals(driver.getTitle(), "Demo web shop","Home is not Displayed");
	Reporter.log("Home Page is Displayed",true);
	
	sa.assertAll();
	}
}
