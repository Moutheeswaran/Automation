package HandngMouse;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class MyntraDragMouse {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opt =  new ChromeOptions();
		opt.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.myntra.com/");
		
		Actions a = new Actions(driver);
		WebElement men = driver.findElement(By.xpath("//div[@data-reactid='19']"));
		a.moveToElement(men).perform();
		driver.findElement(By.xpath("//a[text()='Sneakers']")).click();
		Thread.sleep(2000);
		
		WebElement cb = driver.findElement(By.xpath("//input[@value='Puma']"));
		a.click(cb).perform();
		Thread.sleep(2000);
		
		WebElement slide = driver.findElement(By.xpath("//div[@id='rootRailThumbLeft']"));
		a.clickAndHold(slide).moveByOffset(100, 0).release().perform();
		
		driver.findElement(By.xpath("//h4[contains(text(),'Blktop Rider Suede')]/../..")).click();
		
		Set<String> win = driver.getWindowHandles();
		for(String w:win)
		{
			driver.switchTo().window(w);
		}
		
		driver.findElement(By.xpath("//p[text()='10']")).click();
		driver.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}
}
