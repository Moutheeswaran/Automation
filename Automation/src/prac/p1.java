package prac;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class p1 {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--incognito");
		
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("batman@email.com");
		driver.findElement(By.id("Password")).sendKeys("batman");
		driver.findElement(By.className("login-button")).click();
		
		driver.findElement(By.linkText("Apparel & Shoes")).click();
		WebElement dropdown = driver.findElement(By.id("products-orderby"));
		Select s = new Select(dropdown);
		s.selectByVisibleText("Price: High to Low");
		driver.findElement(By.linkText("Women's Running Shoe")).click();
		WebElement sizedropdown = driver.findElement(By.id("product_attribute_7_7_2"));
		Select s1 = new Select(sizedropdown);
		s1.selectByValue("9");
		driver.findElement(By.xpath("//input[@value='Add to compare list']")).click();
		driver.navigate().back();
		driver.navigate().back();
		driver.findElement(By.linkText("Green and blue Sneaker")).click();
		WebElement sizedropdown2 = driver.findElement(By.id("product_attribute_68_7_13"));
		Select s2 = new Select(sizedropdown2);
		s2.selectByValue("38");
		driver.findElement(By.xpath("//input[@value='Add to compare list']")).click();
		Thread.sleep(3000);
		driver.findElement(By.className("remove-button")).click();
		driver.findElement(By.className("remove-button")).click();
		driver.navigate().back();
		driver.navigate().back();
		driver.findElement(By.className("ico-logout")).click();
		driver.quit();
	}
}
