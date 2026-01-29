package learnWebElementMethods;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethod {

	//gettext, getcssvalue, getattribute
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.xpath("//button[@name='login']")).click();
		WebElement error = driver.findElement(By.xpath("//div[contains(text(),'The email address or mobile number')]"));
		String text = error.getText();
		String color = error.getCssValue("color");
		System.out.println("Text of the Error Message: "+text);
		System.out.println("Color of the Error Message: "+color);
		driver.navigate().back();
		WebElement title = driver.findElement(By.xpath("//a[@title='Kannada']"));
		String link = title.getAttribute("href");
		System.out.println("link of the Kannada: "+link);
		driver.quit();
	}
}
