package learnWebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnClear {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement email = driver.findElement(By.xpath("//input[@type='text']"));
		Thread.sleep(2000);
		email.sendKeys("Mouthees");
		Thread.sleep(2000);
		WebElement pass = driver.findElement(By.xpath("//input[@name='pass']"));
		pass.sendKeys("123456789");
		Thread.sleep(2000);
		email.clear();
		Thread.sleep(2000);
		pass.clear();
		Thread.sleep(2000);
		driver.quit();
	}
}
