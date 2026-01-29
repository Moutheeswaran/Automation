package Handlingpopup;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Fiieupload {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='fullName']")).sendKeys("Mouthees");
		driver.findElement(By.xpath("//input[@id='emailId']")).sendKeys("moutheeswaran@gmail.com");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("1234");
		driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("8760378899");
		WebElement sdropdown = driver.findElement(By.xpath("//select[@id='city']"));
		Select s = new Select(sdropdown);
		s.selectByIndex(1);
		WebElement mdropdown = driver.findElement(By.xpath("//option[text()='HTML']/.."));
		Select s1 = new Select(mdropdown);
		List<WebElement> allele = s1.getOptions();
		int count = allele.size();
		for(int i=0; i<count; i++)
		{
			s1.selectByIndex(i);
		}
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\mouth\\Desktop\\Resume.txt");
		driver.findElement(By.xpath("//button[text()='Create Profile']")).click();
		Thread.sleep(2000);
		driver.quit();
	}
}
