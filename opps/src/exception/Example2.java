package exception;
//Using throw + throws (Checked Exception)
//throws → method declaration

//Checked exception → must handle

class InvalidException extends Exception{
	public InvalidException(String msg) {
		// TODO Auto-generated constructor stub
		super(msg);
	}
}

class DemoThrows{
	static void checkMarks(int marks) throws InvalidException{
		if(marks <35) {
			  throw new InvalidException("marks must be 35  above");
		}
		else {
			System.out.println("passed");
		}
	}
}
public class Example2
{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DemoThrows dt=new DemoThrows();
		InvalidException ie=new InvalidException("hi heelo");
		
		DemoThrow.checkMarks(45);
		try {
			dt.checkMarks(34);
			
		}catch(InvalidException e) {
			  System.out.println("Caught: " + e.getMessage());
        }
		
	
		}
		}
	


