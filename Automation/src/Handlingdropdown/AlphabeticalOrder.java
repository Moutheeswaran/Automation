package Handlingdropdown;

import java.lang.foreign.AddressLayout;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AlphabeticalOrder {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/mouth/Desktop/Automation/Cricketers.html");
		
		List<WebElement> dd = driver.findElements(By.xpath("//select[@id='cricketers']/option"));
		
		ArrayList<String> c = new ArrayList<String>();
		
		for( WebElement cricketers:dd)
		{
			 c.add(cricketers.getText());
		}
		
		Collections.sort(c);
		
		for( String text:c)
		{
			System.out.println(text);
		}
			
		driver.quit();
	}
}
