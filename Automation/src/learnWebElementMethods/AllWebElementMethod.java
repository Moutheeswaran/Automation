package learnWebElementMethods;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllWebElementMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//a[contains(text(),'Create new')]")).click();
		WebElement fn = driver.findElement(By.xpath("//input[@name='firstname']"));
		fn.sendKeys("ABCDE");
		fn.sendKeys(Keys.TAB);
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("12345");
		fn.clear();
		WebElement radio = driver.findElement(By.xpath("//input[@value='2']"));
		radio.click();
		Thread.sleep(2000);
		boolean select = radio.isSelected();
		
		if(select==true)
		{
			System.out.println("Radio Button Selected");
		}
		else
		{
			System.out.println("Radio Button is Not Selected");
		}
		
		WebElement error = driver.findElement(By.xpath("(//i[@class='_5dbc img sp_98fCI7IVTTz sx_54513f'])[1]"));
		boolean display = error.isDisplayed();
		
		if(display==true)
		{
			System.out.println("Warning Symbol Displaying");
		}
		else
		{
			System.out.println("Warning Symbol is Not Displaying");
		}
		
		WebElement lastlink = driver.findElement(By.xpath("//a[text()='Contact uploading and non-users']"));
		String color = lastlink.getCssValue("color");
		System.out.println("color of the lastlink "+color);
		
		String tagname = lastlink.getTagName();
		System.out.println("tagname of the lastlink "+tagname);
		
		String text = lastlink.getText();
		System.out.println("text of the lastlink "+text);
		
		@Nullable
		String href = lastlink.getAttribute("href");
		System.out.println("href of the lastlink "+href);
		
		WebElement radio1 = driver.findElement(By.xpath("//input[@value='1']"));
		Dimension s1 = radio1.getSize();
		int h1 = s1.getHeight();
		int w1 = s1.getWidth();
		
		Point l1 = radio1.getLocation();
		int x1 = l1.getX();
		int y1 = l1.getY();
		
		WebElement radio2 = driver.findElement(By.xpath("//input[@value='2']"));
		Dimension s2 = radio2.getSize();
		int h2 = s2.getHeight();
		int w2 = s2.getWidth();
		
		Point l2 = radio2.getLocation();
		int x2 = l2.getX();
		int y2 = l2.getY();
		
		WebElement radio3 = driver.findElement(By.xpath("//input[@value='-1']"));
		Dimension s3 = radio3.getSize();
		int h3 = s3.getHeight();
		int w3 = s3.getWidth();
		
		Point l3 = radio3.getLocation();
		int x3 = l3.getX();
		int y3 = l3.getY();
		
		if(h1==h2 && h2==h3 && w1==w2 && w2==w3)
		{
			System.out.println("Size are Equal");
		}
		else
		{
			System.out.println("Size are Not Equal");
		}
		
		if(y1==y2 && y2==y3)
		{
			System.out.println("Allignment are Equal");
		}
		else
		{
			System.out.println("Allignment are Not Equal");
		}
		
		WebElement signup = driver.findElement(By.xpath("//button[@name='websubmit']"));
		boolean enable = signup.isEnabled();
		
		if(enable==true)
		{
			System.out.println("Signup Button is Enabled");
		}
		else
		{
			System.out.println("Signup Button is Disabled");
		}
		
		driver.quit();
	}
}
