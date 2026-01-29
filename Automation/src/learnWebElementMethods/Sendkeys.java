package learnWebElementMethods;

import java.awt.RenderingHints.Key;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sendkeys {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		Thread.sleep(2000);
		email.sendKeys("TestEngineer");
		Thread.sleep(2000);
		email.sendKeys(Keys.CONTROL+"A");
		Thread.sleep(2000);
		email.sendKeys(Keys.CONTROL+"C");
		Thread.sleep(2000);
		WebElement pass = driver.findElement(By.xpath("//input[@id='pass']"));
		Thread.sleep(2000);
		pass.sendKeys(Keys.CONTROL+"V");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@name='login']")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		driver.quit();
	}
}
