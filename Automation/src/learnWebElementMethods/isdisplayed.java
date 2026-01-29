package learnWebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isdisplayed {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		boolean logo = driver.findElement(By.xpath("//img[@alt='Facebook']")).isDisplayed();
		
		if(logo==true)
		{
			System.out.println("Logo is Displayed");
		}
		else
		{
			System.out.println("Logo is Not Displayed");
		}
		driver.quit();
		
//		//isselected
//		driver.get("https://demoapps.qspiders.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//section[text()='Check Box']")).click();
//		Thread.sleep(2000);
//		WebElement checkbox = driver.findElement(By.xpath("//input[@id='domain_a']"));
//		Thread.sleep(2000);
//		boolean select = checkbox.isSelected();
//		
//		if(select==true)
//		{
//			System.out.println("checkbox is selected");
//		}
//		else
//		{
//			System.out.println("checkbox is not selected");
//		}
//		
//		//isenable
//		driver.get("https://www.instagram.com/");
//		boolean enable = driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
//		if(enable==true)
//		{
//			System.out.println("Enabled");
//		}
//		else
//		{
//			System.out.println("Disabled");
//		}
//		driver.quit();
	}
}
