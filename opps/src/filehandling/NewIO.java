package filehandling;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class NewIO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			Files.write(Paths.get("sample.txt"), "hello world".getBytes());
			String  cont=Files.readString(Paths.get("sample.txt"));
			System.out.println(cont);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
