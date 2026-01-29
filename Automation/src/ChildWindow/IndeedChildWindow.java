package ChildWindow;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IndeedChildWindow {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://secure.indeed.com/");
		driver.findElement(By.id("login-google-button")).click();
		driver.findElement(By.id("apple-signin-button")).click();
		String parent = driver.getWindowHandle();
		Set<String> allwindow = driver.getWindowHandles();
		Thread.sleep(2000);
		for(String window:allwindow)
		{
			driver.switchTo().window(window);
			if(!parent.equals(window)) {
				driver.close();
			}
		}
		Thread.sleep(5000);
		driver.quit();
	}
}
