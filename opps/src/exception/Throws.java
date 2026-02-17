package exception;

class Gre{
	static void fun() throws IllegalAccessException{
		System.out.println("inside fun ()");
		throw new IllegalAccessException("demo");
	}
}
public class Throws {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		    
		  
		  try {
	            Gre.fun();
	        }
		  catch (IllegalAccessException e) {
			  System.out.println("caught in main");
		  }
	}

}
