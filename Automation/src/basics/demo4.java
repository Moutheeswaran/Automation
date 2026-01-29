package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo4 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		String title=driver.getTitle();
		String url=driver.getCurrentUrl();
		
		String expectedTitle="Facebook – log in or sign up";
		String expectedUrl="https://www.facebook.com/";
		
		if(title.equals(expectedTitle) && url.equals(expectedUrl))
		{
			System.out.println("Pass");
		}	else{
			System.out.println("fail");
		}
		driver.quit();
	}
}
