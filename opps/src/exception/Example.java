package exception;

//Using throw (Unchecked Exception)
//throw → used inside method
//
//Unchecked exception → throws not required
class DemoThrow{
	static void checkMarks(int marks) {
		if(marks<35) {
			throw new ArithmeticException("marks must above 35 to pass");
		}
		else {
			System.out.println("passed");
		}
	}
}
public class Example {
public static void main(String [] args) {
	DemoThrow dt=new DemoThrow();
	
	try {
		dt.checkMarks(34);
	}catch(ArithmeticException e) {
		System.out.println("caugh :"+e.getMessage());
	}
	dt.checkMarks(45);
}
}
