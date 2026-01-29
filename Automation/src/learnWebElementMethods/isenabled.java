package learnWebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class isenabled {

public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://www.instagram.com/");
	boolean enable = driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
	if(enable==true)
	{
		System.out.println("Enabled");
	}
	else
	{
		System.out.println("Disabled");
	}
	driver.quit();
}
}
