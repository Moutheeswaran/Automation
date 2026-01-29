package HandlingFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoApps {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Frames']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='iframes']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Nested with Multiple iframe']")).click();Thread.sleep(2000);
		
		WebElement f = driver.findElement(By.xpath("//aside//descendant::iframe"));
		driver.switchTo().frame(f);Thread.sleep(2000);
		String gmail = driver.findElement(By.xpath("//p[text()='Admin@gmail.com']")).getText();
		String pass = driver.findElement(By.xpath("(//p[text()='Admin@1234'])[1]")).getText();
		String conpass = driver.findElement(By.xpath("(//p[text()='Admin@1234'])[2]")).getText();
		
		WebElement f1 = driver.findElement(By.xpath("//div[@class='form_container']/child::iframe"));
		driver.switchTo().frame(f1);
		
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys(gmail);
		
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		driver.findElement(By.id("password")).sendKeys(pass);
		
		driver.switchTo().parentFrame();
		driver.switchTo().frame(2);
		driver.findElement(By.id("confirm")).sendKeys(conpass);
		Thread.sleep(3000);
		
		driver.quit();
	}
}
