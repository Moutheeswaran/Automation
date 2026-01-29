package Findelements;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class a1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		List<WebElement> al = driver.findElements(By.tagName("a"));
//		WebElement l = al.get(0);
//		@Nullable
//		String link = l.getAttribute("href");
//		System.out.println(link);
//		driver.quit();
		
		int count = al.size();
		System.out.println("Total no of link "+count);
		
		for(WebElement l:al)
		{
			@Nullable
			String link = l.getAttribute("href");
			System.out.println(link);
		}
		driver.quit();
	}
}
