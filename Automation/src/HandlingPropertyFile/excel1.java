package HandlingPropertyFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class excel1 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream f = new FileInputStream("./data/testscript.xlsx");
		Workbook w = WorkbookFactory.create(f);
		
		String url = w.getSheet("login").getRow(1).getCell(0).getStringCellValue();
		String un = w.getSheet("login").getRow(1).getCell(1).getStringCellValue();
		String pwd = w.getSheet("login").getRow(1).getCell(2).getStringCellValue();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(url);
		
		driver.findElement(By.xpath("//input[contains(@aria-label,'username')]")).sendKeys(un);
		driver.findElement(By.xpath("//input[@aria-label='Password']")).sendKeys(pwd);
	}
}
