package Handlingpopup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HiddenDivision {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Popups']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Hidden division']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Add Customer']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='customerName']")).sendKeys("Mouthees");
		driver.findElement(By.xpath("//input[@id='customerEmail']")).sendKeys("moutheeswaran@gmail.com");
		WebElement popup = driver.findElement(By.xpath("//select[@id='prod']"));
		Select s = new Select(popup);
		s.selectByIndex(1);
		
		driver.findElement(By.xpath("//textarea[@name='message']")).sendKeys("Laptop");
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		
		driver.quit();
	}
}
