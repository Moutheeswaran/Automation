package HandngMouse;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Rightlick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/ui/button/buttonRight?sublist=1");
		WebElement rc = driver.findElement(By.id("btn_a"));
		Actions a = new Actions(driver);
		a.contextClick(rc).perform();Thread.sleep(2000);
		
		WebElement y = driver.findElement(By.xpath("//div[text()='Yes']"));
		a.click(y).perform();Thread.sleep(2000);
		
		driver.quit();
	}
}
