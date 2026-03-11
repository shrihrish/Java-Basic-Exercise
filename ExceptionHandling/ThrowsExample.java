package ExceptionHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ThrowsExample {
	
	public static void findfile() throws IOException{
		
		File newfile = new File("test.txt");
		FileInputStream stream = new FileInputStream(newfile);
		
	}

	public static void main(String[] args) {
		
		try {
			findfile();
		}
		catch(IOException e) {
			System.out.println(e);
		}

	}

}
