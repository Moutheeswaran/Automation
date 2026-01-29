package Findelements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class a3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		WebElement input = driver.findElement(By.xpath("//input[@class='desktop-searchBar']"));
		input.click();
		input.sendKeys("shoes");
		Thread.sleep(2000);
		List<WebElement> as = driver.findElements(By.xpath("//li[contains(text(),'Shoes')]"));
		
		int count = as.size();
		System.out.println("No of Suggestion "+count);
		
		for( WebElement s:as)
		{
			String text = s.getText();
			System.out.println(text);
		}
		driver.findElement(By.xpath("//li[contains(text(),'Shoes')][last()]")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}
}
