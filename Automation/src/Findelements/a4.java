package Findelements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class a4 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys("iphone14promax"+Keys.ENTER);
		List<WebElement> name = driver.findElements(By.xpath("//div[contains(text(),'Apple iPhone')]"));
		List<WebElement> price = driver.findElements(By.xpath("//div[contains(text(),'Apple iPhone')]/../../div[2]/div[1]"));
		
		int count = name.size();
		int count1 = price.size();
		System.out.println(count +"  "+ count1);
		
		for(int i=0; i<count; i++)
		{
			WebElement an = name.get(i);
			System.out.print(an.getText()+ "         ");
			WebElement ap = price.get(i);
			System.out.println(ap.getText());
		}
		
//		for( WebElement n:name)
//		{
//			
//		for( WebElement p:price)
//		{ 
//			String names = n.getText();
//			System.out.println(names);
//			
//			String prices = p.getText();
//			System.out.println(prices);
//		}
//		}
		
		driver.quit();
	}
}
