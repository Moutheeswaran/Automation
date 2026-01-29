package HandngMouse;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickandHold {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		driver.findElement(By.xpath("//input[@id='userName']")).sendKeys("Mouthees");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("12345");
		
		Actions a = new Actions(driver);
		WebElement eye = driver.findElement(By.xpath("//button[@tabindex='0']"));
		a.clickAndHold(eye).perform();Thread.sleep(5000);
		
		driver.quit();
	}
}
