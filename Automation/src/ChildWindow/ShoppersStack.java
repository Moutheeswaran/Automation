package ChildWindow;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShoppersStack {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://shoppersstack.com/products_page/30");
		driver.findElement(By.id("compare")).click();
       // driver.findElement(By.id("electronics")).click();
        String parentW = driver.getWindowHandle();
        Set<String> allw = driver.getWindowHandles();
        for( String w:allw)
        {
        	driver.switchTo().window(w);
        	@Nullable
			String tittle = driver.getTitle();
        	if(tittle.contains("Flipkart"))
        	{
        		break;
        	}
        }
        driver.findElement(By.name("q")).sendKeys("Iphone");
	}
}
