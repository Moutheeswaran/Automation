package p;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class makemytrip {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.makemytrip.com/");
		
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='From']")).click();
		driver.findElement(By.xpath("//input[@aria-autocomplete='list']")).sendKeys("bangalore");
		driver.findElement(By.xpath("//span[text()='Bengaluru']")).click();
		
		driver.findElement(By.xpath("//input[@id='toCity']")).click();
		driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("goa");
		driver.findElement(By.xpath("//p[contains(text(),'Goa (North)')]")).click();
		
		//driver.findElement(By.xpath("//label[@for='departure']")).click();
		driver.findElement(By.xpath("(//p[text()='10'])[1]")).click();
		
		driver.findElement(By.xpath("//a[text()='Search']")).click();
		
	}
}
