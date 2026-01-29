package filelib;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * it is a generic class containing generic methods to perform data driven testing
 * in property file and excel file
 */
public class filelib1 {

/**
 * it is a generic method to read data from data file
 * @param key  
 * @return the value based on the mentioned key
 * @throws IOException
 */
	
	public String getPropertyData(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./data/commondata.properties");
		Properties p =  new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;
	}
}
