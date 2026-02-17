package collections;

import java.util.*;

public class ArrysList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	List<String> li=new ArrayList();
	//add
	li.add("java");
	li.add("python");
	li.add("c++");
	li.add("c");
	li.add("DSA");
	li.add("DSA");
	li.add("DSAr");
	li.add("jdshaj");
	li.add("for");
	 // use indexOf() to find the first occurrence of an element in the list
    System.out.println("Elements of List are:");
    System.out.println(li);
    int i=li.indexOf("DSA");
    System.out.println(i);
    
    int j=li.lastIndexOf("DSA");
    System.out.println(j);
//
    for(String s:li) {
    	System.out.println(s);
    
   	
    }
	//set
	li.set(2, "c+++");
	
   	System.out.println(li);
    // Now remove element from the above list present at 1st index

   	//add
   	li.add(1,"javaaa");
   	System.out.println(li);
    
   	//remove
   	li.remove(1);
   	System.out.println(li);
   	li.remove("DSAr");
   	System.out.println(li);
   	
    // Accessing elements using get() method

   	String f1=li.get(3);
   	String se=li.get(4);
   	String n0=li.get(5);
   	
   	System.out.println(f1);
	System.out.println(se);
	System.out.println(n0);
	
    // Checking if element is present using contains() method

	boolean ispresent=li.contains("DSAr");
	boolean ispresentt=li.containsAll(li);
	boolean ispresenttt=li.isEmpty();
	
	
	
	
	System.out.println(ispresent);
	System.out.println(ispresentt);
	System.out.println(ispresenttt);
	
	 // Using  for loop for iteration
    for (int h = 0; h < li.size(); h++) {

        // Using get() method to access particular element
        System.out.print(li.get(h) + " ");
        //clear();This method is used to remove all the elements in the list. However, the reference of the list created is still stored
        
       
    }
 
    System.out.println("/n");
    li.add(4,"c/r");
    System.out.println(li); 
    

	}

}
