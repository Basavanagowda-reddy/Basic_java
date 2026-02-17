package exception;


class Greak{
	static void fun() {
		try {
			throw new NullPointerException("max");
			
		}catch(NullPointerException e) {
			System.out.println("caught inisde fun()" +e);
			throw e;
		}
		
	}
}
public class Throwsss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Greak gk=new Greak();
           try {
        	   gk.fun();
           }
           catch(NullPointerException e) {
        	   System.out.println("caught in amin");
           }
	}

}
