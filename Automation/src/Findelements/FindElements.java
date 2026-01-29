package Findelements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElements {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.fb.com");
		List<WebElement> ae = driver.findElements(By.tagName("a"));
//  	WebElement ele = ae.get(0);
//		String text = ele.getText();
//		System.out.println(text);
//		driver.quit();
		
		int count = ae.size();
		System.out.println("Total no of Links "+count);
		for(int i=0; i<count; i++)
		{
			WebElement ele = ae.get(i);
			String text = ele.getText();
			System.out.println(text);
		}
		driver.quit();
	}
}
