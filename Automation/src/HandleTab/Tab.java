package HandleTab;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;


public class Tab {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://pib.gov.in/");Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		WebElement lang = driver.findElement(By.xpath("//select[@aria-label='Language Selection']"));
		Select s = new Select(lang);Thread.sleep(2000);
	    s.selectByIndex(1);Thread.sleep(2000);
	    driver.switchTo().alert().accept();
	    
	    driver.findElement(By.xpath("//a[text()='Ministry of Education']")).click();
	    driver.switchTo().alert().accept();
	    
	    Set<String> allw = driver.getWindowHandles();
	    Iterator<String> i = allw.iterator();
	    while(i.hasNext())
	    {
	    	String s1 = i.next();
	    	driver.switchTo().window(s1);
	    }
	    
		System.out.println(driver.getTitle());
	    driver.quit();
	}
}
