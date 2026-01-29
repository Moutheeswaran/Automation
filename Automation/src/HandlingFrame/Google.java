package HandlingFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Google {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.google.com/");
		driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
		
		driver.switchTo().frame(0);
		Actions a = new Actions(driver);
		WebElement yt = driver.findElement(By.xpath("//span[text()='YouTube Music']"));
		a.scrollToElement(yt).perform();
		yt.click();
		
		//driver.switchTo().frame(0);
		//driver.findElement(By.xpath("//input[@id='input']")).sendKeys("achv");
		driver.quit();
	}
}
