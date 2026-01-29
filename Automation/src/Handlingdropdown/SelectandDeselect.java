package Handlingdropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectandDeselect {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/mouth/Desktop/Automation/Cricketers.html");
		
		 WebElement dd = driver.findElement(By.xpath("//select[@id='cricketers']"));
		 
		 Select s = new Select(dd);
		 
		 List<WebElement> option = s.getOptions();
		 
		 int count = option.size();
		 //select in ascending order
		 for(int i=0; i<count; i++)
		 {
			 s.selectByIndex(i);
		 }
		 Thread.sleep(2000);
		//deselect in descending order
		 for(int i=count-1; i>=0; i--)
		 {
			 s.deselectByIndex(i);
		 }
		 Thread.sleep(2000);
		 driver.quit();
	}
}
