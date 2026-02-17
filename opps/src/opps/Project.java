package opps;

import java.util.Scanner;




class Gfg{
	static  class Employee{
		String name;
		long id;
		String Designation;
		double exp;
		int age;
		
		
			
	}
	static int num;
	static int max=20;
	
	// Array of Employees to store the
	// data in the form of the Structure
	// of the Array
	static Employee emp[]=new Employee[max];
	static Employee tememp[]=new Employee[max];
	static Employee sortemp[]=new Employee[max];
	static Employee sortemp1[]=new Employee[max];
	 static Scanner sc=new Scanner(System.in);
	 
	
	static void build() {
		System.out.println("build the tabke\n");
		System.out.println("maximun entries can be "+ max);
		System.out.println("enter the number of "+"entries required ");
		num =sc.nextInt();
		
		if(num>20) {
			System.out.println("maximum number of"+ "entries are 20");
			num=20;
		}
		System.out.println("enter the following data:");
		for(int i=0;i<num; i++) {
			
			emp[i]=new Employee();
			System.out.println("name ");
			emp[i].name=sc.next();
			
			System.out.println("Employee Id");
			emp[i].id=sc.nextLong();
			
			System.out.println("Desiganation");
			emp[i].Designation=sc.next();
			
			System.out.println("Experince");
			emp[i].exp=sc.nextDouble();
			
			System.out.println("Age");
			emp[i].age=sc.nextInt();
			
		} 
		showMenu();
		}
	

	// Function to insert the data into
	// given data type
	static void insert() {
		
		if(num<max) {
			int i=num;
			num++;
			
			emp[i] = new Employee(); 
			System.out.println("enter the informTIOMN of the employee");
			
			System.out.print("Name ");
	        emp[i].name = sc.next();
	        System.out.print(" emp id ");
	        emp[i].id = sc.nextInt();
	        System.out.print("Desigantion ");
	        emp[i].Designation = sc.next();
	        System.out.print("Experince ");
	        emp[i].exp = sc.nextDouble();
	        System.out.print("Age ");
	        emp[i].age = sc.nextInt();
	        
		}
		else {
	        System.out.println("Employee Table Full");

	}
		showMenu();
	}
	
	
	// Function to delete record at index i
	
	static void deleteIndex(int n) {
		for(int j=n;j<num-1;j++) {
			emp[j].name=emp[j+1].name;
			emp[j].id=emp[j+1].id;
			emp[j].Designation=emp[j+1].Designation;
			emp[j].exp=emp[j+1].exp;
			emp[j].age=emp[j+1].age;
			
		}
		return;
	}
	// Function to delete record
	static void deleteRecord() {
		 System.out.println("Enter the Employee ID "+ "to Delete Record");

		 long code=sc.nextInt();
		 
		 for(int i=0;i<num;i++) {
			 if(emp[i].id==code) {
				 deleteIndex(i);
				 num--;
				 break;
			 }
		 }
		 showMenu();
	}
	
	static void serachRecord() {
		System.out.println("enter the employee Id to serach the recored");
		
		long id=sc.nextInt();
		
		for(int i=0;i<num;i++) {
			if(emp[i].id==id) {
				System.out.println("name of employee "+ emp[i].name);
				System.out.println("employee id "+ emp[i].id);
				System.out.println("employee Desigantion "+ emp[i].Designation);
				System.out.println("employee experince "+ emp[i].exp);
				System.out.println("employee age "+ emp[i].age);
				break;
			}
		}
		showMenu();
	}

	//function to showmenu
	static void showMenu() {
		// TODO Auto-generated method stub
		 System.out.println("-------------------------"
		         + "Gks Employee"
		         + " Management System"
		         + "-------------------------\n");
		 System.out.println("Available Options:\n");
		    System.out.print("Build Table         (1)\n");
		    System.out.print("Insert New Entry    (2)\n");
		    System.out.print("Delete Entry        (3)\n");
		    System.out.print("Search a Record     (4)\n");
		    System.out.print("Exit                (5)\n"); 
		   int option=sc.nextInt();
		if(option ==1) {
			   build();
		   }
		else if(option==2) {
			insert();
		}
		else if(option==3) {
			deleteRecord();
		}
		else if(option == 4) {
			serachRecord();
		}
		else if(option ==5) {
			return;
			//exit
		}
		else {
			System.out.println("expected option within are 1/2/3/4/5");
		}
//		showMenu();
		
	}
	
	}

public class Project {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Gfg m=new Gfg();
//           m.showMenu();
		Gfg.showMenu();
	}

}
