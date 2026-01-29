package HandngMouse;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.myntra.com/");
		Actions a = new Actions(driver);
		a.scrollByAmount(0, 2000).pause(2000).perform();
		Thread.sleep(2000);
		
		WebElement scroll = driver.findElement(By.xpath("//strong[text()='MYNTRA APP']"));
		a.scrollToElement(scroll).perform();
		Thread.sleep(2000);
		
		driver.quit();
	}
}
