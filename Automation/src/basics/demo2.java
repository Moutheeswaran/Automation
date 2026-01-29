package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/v1/index.html");Thread.sleep(2000);
		driver.findElement(By.id("user-name")).sendKeys("standard_user");Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("secret_sauce");Thread.sleep(2000);
		driver.findElement(By.className("btn_action")).click();Thread.sleep(7000);
		driver.findElement(By.className("bm-burger-button")).click();Thread.sleep(2000);
		driver.findElement(By.linkText("Logout")).click();Thread.sleep(2000);
		driver.quit();
	}
}
