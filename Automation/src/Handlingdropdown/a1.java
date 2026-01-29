package Handlingdropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class a1 {
 
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
		
		WebElement code = driver.findElement(By.xpath("//select[@id='country_code']"));
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("9876543210");Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='male']")).click();
		WebElement country = driver.findElement(By.xpath("//select[@id='select3']"));
		WebElement state = driver.findElement(By.xpath("//select[@id='select5']"));
		WebElement quantity = driver.findElement(By.xpath(" //select[@id='select7']"));
		WebElement city = driver.findElement(By.xpath("//label[@for='cities']/../select"));
		
		Select s = new Select(code);
		s.selectByIndex(0);Thread.sleep(2000);
		
		Select s1 = new Select(country);
		s1.selectByVisibleText("India");Thread.sleep(2000);
		
		Select s2 = new Select(state);
		s2.selectByVisibleText("Tamil Nadu");Thread.sleep(2000);
		
		Select s3 = new Select(city);
		s3.selectByVisibleText("Tiruppur");Thread.sleep(2000);
		
		Select s4 = new Select(quantity);
		s4.selectByValue("2");Thread.sleep(2000);
		
		driver.quit();
	}
}
