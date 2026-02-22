package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileWriter write=new FileWriter("myfile.txt");
			write.write("hi this is basava the file hava somw data");
			write.close();
			  
            System.out.println("Successfully written.");
            
		} catch (IOException e) {
			   System.out.println("An error has occurred.");
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
