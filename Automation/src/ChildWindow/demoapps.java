package ChildWindow;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoapps {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		driver.findElement(By.xpath("//a[text()='Multiple Windows']")).click();
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Set<String> allwindow = driver.getWindowHandles();
		Thread.sleep(2000);
		for(String window:allwindow)
		{
			driver.switchTo().window(window);
			@Nullable
			String text = driver.getTitle();
			if(text.contains("Watch")) {
				break;
			}
		}
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();Thread.sleep(5000);
	}
}
