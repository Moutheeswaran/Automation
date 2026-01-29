package Handlingdropdown;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Present {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
	    System.out.println("Enter a Name ");
	    String key = s.nextLine();
	    
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/mouth/Desktop/Automation/Cricketers.html");
		
		List<WebElement> dd = driver.findElements(By.xpath("//select[@id='cricketers']/option"));
		
		List<String> list = new ArrayList<String>();
		
		for( WebElement c:dd)
		{
			String name = c.getText();
			list.add(name);
		}
	    
	    if(list.contains(key))
	    {
	    	System.out.println(key +" is present ");
	    }
	    else
	    {
	    	System.out.println(key +" is not present");
	    }
	
	    driver.quit();
	}
}
