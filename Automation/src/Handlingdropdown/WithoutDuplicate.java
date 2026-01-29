package Handlingdropdown;

import java.time.Duration;
import java.util.List;
import java.util.TreeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithoutDuplicate {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/mouth/Desktop/Automation/Cricketers.html");
		
		List<WebElement> dd = driver.findElements(By.xpath("//select[@id='cricketers']/option"));
		
		TreeSet<String> list = new TreeSet<String>();
		
		for( WebElement text:dd)
		{
			list.add(text.getText());
		}
		
		for( String text:list)
		{
			System.out.println(text);
		}
		
		driver.quit();
	}
}
