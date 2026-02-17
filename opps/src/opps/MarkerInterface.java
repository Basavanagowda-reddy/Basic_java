package opps;

import java.io.Serializable;

class Person implements Serializable{
	public Person() {
		System.out.println("person object crated");
	}
}
class Animal{
	public Animal() {
		System.out.println("animal object created");
	}
}
public class MarkerInterface {
public static void main(String [] args) {
	
	Person person = new Person();
	//Driver Code Starts
	        Animal animal = new Animal();
	        if(person instanceof Serializable) {
	        	System.out.println("person is  serliaziblw");
	        }
	        else {
	        	System.out.println("person is not serilazable");
	        }
	        
	        if(animal instanceof Serializable) {
	        	System.out.println("animal is  serliaziblw");
	        }
	        else {
	        	System.out.println("animal is not serilazable");
	        }
}
}

//A Marker Interface in Java is an interface that contains no methods or fields. It is used to mark a class so that the Java runtime or compiler can identify some special behavior or capability of that class.
//
//Example:
//
//public interface Serializable{ }
//Marker interfaces give information to the JVM or compiler about:
//
//How to treat the object
//What operation is allowed or disallowed
//What special behavior should be applied