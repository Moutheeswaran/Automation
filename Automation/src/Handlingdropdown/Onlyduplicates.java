package Handlingdropdown;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Onlyduplicates {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/mouth/Desktop/Automation/Cricketers.html");
		
		List<WebElement> dd = driver.findElements(By.xpath("//select[@id='cricketers']/option"));
		
		HashSet<String> unique = new HashSet<String>();
		
		for( WebElement c:dd)
		{
			String text = c.getText();
			
			if(unique.add(text)==false)
			{
				System.out.println(text);
			}
		}
		
		driver.quit();
	}
}
