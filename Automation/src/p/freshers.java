package p;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class freshers {

	public static void main(String[] args) throws IOException, InterruptedException {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.freshersworld.com/");
		driver.findElement(By.xpath("//span[text()='REGISTER NOW']")).click();
		
		FileInputStream f1 = new FileInputStream("./data/commondata.properties");
		Properties p = new Properties();
		p.load(f1);
		String name = p.getProperty("name");
		String email = p.getProperty("email");
		
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys(name);
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys(email);
		
		FileInputStream f2 = new FileInputStream("./data/testscript.xlsx");
		Workbook w = WorkbookFactory.create(f2);
		String mob = w.getSheet("freshers").getRow(1).getCell(0).getStringCellValue();
		String age = w.getSheet("freshers").getRow(1).getCell(1).getStringCellValue();
		
		driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys(mob);
		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys(age);
		
		WebElement dd = driver.findElement(By.xpath("//select[@id='course']"));
		Select s = new Select(dd);
		s.selectByVisibleText("BCA");
		Thread.sleep(3000);
		
		driver.quit();
	}
}
