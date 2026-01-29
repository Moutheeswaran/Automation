package filelib;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

public class f2 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		f1 f = new f1();
		String data1 = f.getExcelData("sheet1", 1, 1);
		System.out.println(data1);
		//String data2 = f.getExcelData("login", 1, 1);
		//System.out.println(data2);
		
		f.writeExcelData("sheet1", 1, 1, "Samsung s20");
	}
}
