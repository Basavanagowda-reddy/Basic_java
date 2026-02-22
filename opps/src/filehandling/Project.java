package filehandling;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;

public class Project {
	static final String File_name="student.txt";
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		while(true) {
			    System.out.println("\n1. Add Student");
	            System.out.println("2. View Students");
	            System.out.println("3. Exit");
	            System.out.print("Choose option: ");
	            
	            int choice=sc.nextInt();
	            sc.nextLine();
	            
	            switch(choice) {
	            case 1:
	            	System.out.print("enter student name :");
	            	String name=sc.nextLine();
	            	
	            	System.out.print("Enter Marks: ");
                    String marks = sc.nextLine();
                    String data=name +"_" +marks +"\n";
	            	
                    try {
						Files.write(Paths.get(File_name),data.getBytes(), 
								StandardOpenOption.CREATE,StandardOpenOption.APPEND);
						 System.out.println("Student added successfully!");
		                    break;
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
                    break;
	            case 2:
	            	if(Files.exists(Paths.get(File_name))) {
	            		try {
							List<String> lines=Files.readAllLines(Paths.get(File_name));
							 System.out.println("\n--- Student Records ---");
							 for(String line:lines) {
								 System.out.println(line);
							 }
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
	            		
	            	}
	            	else {
	            		System.out.println("no records found");
	            	}
	            	break;
	            	
	            case 3:
                    System.out.println("Exiting...");
                    return;
                    
	            default:
                    System.out.println("Invalid choice!");
	            }
	            
	            
	            
		}
	}
}
