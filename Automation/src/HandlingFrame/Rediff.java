package HandlingFrame;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Rediff {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.rediff.com/");Thread.sleep(2000);
		
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//span[text()='NSE']")).click();
		
		String parent = driver.getWindowHandle();
		Set<String> all = driver.getWindowHandles();
		for(String id:all)
		{
			driver.switchTo().window(parent);
			if(parent.equals(id))
			{
				
				break;
			}
		}
		driver.findElement(By.xpath("//a[@class='signin']")).click();
		driver.findElement(By.xpath("//input[@class='email-input']")).sendKeys("abcd");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("1234");
		Thread.sleep(2000);
		driver.quit();
	}
}
