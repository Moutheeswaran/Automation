package prac;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class p2 {

	public static void main(String[] args) {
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
		
		driver.findElement(By.linkText("Digital downloads")).click();
		WebElement dropdown = driver.findElement(By.id("products-orderby"));
		Select s = new Select(dropdown);
		s.selectByVisibleText("Price: High to Low");
		driver.findElement(By.xpath("(//img[@title='Show details for Music 2'])[1]")).click();
		driver.findElement(By.className("email-a-friend-button")).click();
		driver.findElement(By.id("FriendEmail")).sendKeys("admin123@email.com");
		driver.findElement(By.id("PersonalMessage")).sendKeys("How is the Music");
		driver.findElement(By.className("send-email-a-friend-button")).click();
		String text = driver.findElement(By.className("result")).getText();
		System.out.println(text);
		driver.findElement(By.className("ico-logout")).click();
		driver.quit();
	}
}
