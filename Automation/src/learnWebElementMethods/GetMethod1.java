package learnWebElementMethods;

import java.net.http.WebSocket;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethod1 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[contains(@data-testid,'open-registration')]")).click();
		WebElement firstname = driver.findElement(By.xpath("//input[@name='firstname']"));
		Dimension s1 = firstname.getSize();
		int h1 = s1.getHeight();
		int w1 = s1.getWidth();
		Point p1 = firstname.getLocation();
		int xaxis1 = p1.getX();
		int yaxis1 = p1.getY();
		
		WebElement surname = driver.findElement(By.xpath("//input[@name='lastname']"));
		Dimension s2 = surname.getSize();
		int h2 = s2.getHeight();
		int w2 = s2.getWidth();
		Point p2 = surname.getLocation();
		int xaxis2 = p2.getX();
		int yaxis2 = p2.getY();
		driver.quit();
		
		if(h1==h2 && w1==w2)
		{
			System.out.println("Height and width are Same");
		}
		else
		{
			System.out.println("Height and Width are Not Same");
		}
		
		if(yaxis1==yaxis2)
		{
			System.out.println("yaxis are Same");
		}
		else
		{
			System.out.println("yaxis are not Same");
		}
	}
}
