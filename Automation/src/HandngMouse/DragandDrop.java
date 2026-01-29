package HandngMouse;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
		driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
		Thread.sleep(2000);

		Actions a = new Actions(driver);
		List<WebElement> all = driver.findElements(By.className("draggable"));
		WebElement d1 = driver.findElement(By.xpath("(//div[contains(@class,'drop-column')])[1]"));
		WebElement d2 = driver.findElement(By.xpath("(//div[contains(@class,'drop-column')])[2]"));
		// System.out.println(d1.getText()+" "+d2.getText());
		for (WebElement al : all) {
			String text = al.getText();
			if (text.contains("Mobile")) {
				a.dragAndDrop(al, d1).perform();
				Thread.sleep(5000);
			} else if (text.contains("Laptop")) {
				a.dragAndDrop(al, d2).perform();
			}
		}
		Thread.sleep(3000);
		driver.quit();
	}
}
