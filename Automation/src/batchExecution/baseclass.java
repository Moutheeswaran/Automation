package batchExecution;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class baseclass {
	public static WebDriver driver;
@BeforeTest
	public void openbrowser() {
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--incognito");
		
		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/login");
	}
@BeforeMethod
	public void loginn() {
		//driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("admin123@email.com");;
		driver.findElement(By.id("Password")).sendKeys("12345678");;
		driver.findElement(By.className("login-button")).click();
	}
@AfterMethod
	public void logoutt() {
		driver.findElement(By.className("ico-logout")).click();
	}
@AfterTest
	public void closebrowser() {
		driver.quit();
	}
}
