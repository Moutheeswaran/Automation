package HandlingPropertyFile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream f = new FileInputStream("./data/testscript.xlsx");
		Workbook w = WorkbookFactory.create(f);
		String value = w.getSheet("sheet1").getRow(1).getCell(3).getStringCellValue();
		System.out.println(value);
	}
}
