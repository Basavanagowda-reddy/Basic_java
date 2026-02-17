package exception;

class Tests{
	static void validate(int num) throws Exception{
		if(num==0) {
			throw new Exception("number cannot be zero");
		}
		  System.out.println("Valid number");
    }
	}

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
            Tests.validate(0);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
	}

}
