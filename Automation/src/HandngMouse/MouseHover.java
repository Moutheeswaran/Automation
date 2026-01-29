package HandngMouse;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.vtiger.com/");
		Actions a = new Actions(driver);
		WebElement com = driver.findElement(By.id("companyDropdown"));
		a.moveToElement(com).perform();
		
		driver.findElement(By.xpath("//a[text()='Contact Us']")).click();
		WebElement con = driver.findElement(By.xpath("//p[contains(text(),'Bengaluru')]/../p[2]"));
		String text = con.getText();
		System.out.println(text);
		
		driver.quit();
	}
}
