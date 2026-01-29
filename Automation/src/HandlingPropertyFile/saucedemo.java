package HandlingPropertyFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.hpsf.Property;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class saucedemo {

	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("./data/commondata.properties");
		Properties p = new Properties();
		p.load(fis);
		String url = p.getProperty("url1");
		
		FileInputStream fis1 = new FileInputStream("./data/testscript.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		wb.getSheet("saucedemo").getLastRowNum();
		
		
	}
}
