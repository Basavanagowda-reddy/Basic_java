package exception;

public class Final_finaly {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=5;
		final int b=9;
		
		
		try {
			System.out.println("inside the tye block");
			int res=a/0;
		}catch(ArithmeticException e){
			System.out.println("exception is caught: "+e.getMessage());
		}
		finally {
			System.out.println("final always excutes");
		}
	}

}
