package filelib;

import java.io.IOException;

public class filelib2 {

	public static void main(String[] args) throws IOException {
		filelib1 f = new filelib1();
		String url = f.getPropertyData("url");
		System.out.println(url);
		
		String un = f.getPropertyData("un");
		System.out.println(un);
	}
}
