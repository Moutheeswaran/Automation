package prac;

import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class p {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.myntra.com/");
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		int count = links.size();
		System.out.println("Total Links is "+count);
		
		for( WebElement l:links)
		{
			@Nullable
			String link = l.getAttribute("href");
			System.out.println(link);
		}
	}
}
