package basics;

import org.openqa.selenium.chrome.ChromeDriver;

public class DemoA {

	public static void main(String[] args) throws InterruptedException  {
		ChromeDriver driver = new ChromeDriver();Thread.sleep(2000);
		driver.get("https://www.facebook.com");Thread.sleep(2000);
		driver.navigate().to("https://www.instagram.com");Thread.sleep(2000);
		driver.navigate().back();Thread.sleep(2000);
		driver.navigate().forward();Thread.sleep(2000);
		driver.navigate().refresh();Thread.sleep(2000);
		driver.quit();
	}
}
