package HandlingFrame;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Hdfc {

	public static void main(String[] args) {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-Notifications");
		
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.hdfc.bank.in/");
		driver.findElement(By.xpath("//a[@title='NetBanking']")).click();
		
		String parent = driver.getWindowHandle();
		Set<String> all = driver.getWindowHandles();
		for( String a:all)
		{
			driver.switchTo().window(a);
			if(!parent.equals(a))
			{
				break;
			}
		}
		
		WebElement frame = driver.findElement(By.tagName("frame"));
		driver.switchTo().frame(frame);
		driver.findElement(By.xpath("(//a[contains(text(),'Know')])[2]")).click();
		
		Set<String> allw = driver.getWindowHandles();
		ArrayList<String> tabs = new ArrayList<String>(allw);
		driver.switchTo().window(tabs.get(2));
		
		List<WebElement> lang = driver.findElements(By.xpath("//a[text()='Bengali']/parent::span/child::a"));
		
		ListIterator<WebElement> i = lang.listIterator(lang.size());
		while(i.hasPrevious())
		{
			String text = i.previous().getText();
			System.out.println(text);
		}
		
//		driver.quit();
 		
	}
}
