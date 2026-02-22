package filehandling;

import java.io.File;
import java.io.IOException;

public class Createfile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
		File  ob=new File("myfile.txt");
		
		
			if(ob.createNewFile()) {
				System.out.println("file created :"+ob.getName());
			}
			else {
				System.out.println("filr already exist");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("An error has occured");
			e.printStackTrace();
		}

	}

}
