package exception;



class Demo{
	static void checkAge(int age) {
		if(age<18) {
			throw new ArithmeticException("age must be 18 or above");
		}
	}
}
public class Throwss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
       Demo.checkAge(15);	
  
	}

}
