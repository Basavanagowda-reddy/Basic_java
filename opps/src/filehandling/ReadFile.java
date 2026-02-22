package filehandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		File obj=new File("myfile.txt");
		try {
			Scanner read=new Scanner(obj);
			
			while(read.hasNextLine()) {
				String data=read.nextLine();
				System.out.println(data);
			}
			read.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
