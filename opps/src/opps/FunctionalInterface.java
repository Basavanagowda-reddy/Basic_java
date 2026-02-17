package opps;

//A functional interface in Java is an interface that has only one abstract method, making it suitable for use with lambda expressions and method references
interface Squre{
	int calculte(int y);
}

public class FunctionalInterface {
	  
    public static void main(String[] args) {
      int a=5;
      Squre s=(int x) -> x*x;
      int an=s.calculte(a);
System.out.println(an);
      //      new Thread(()-> System.out.println("New thread created")).start();
    new Thread(new Runnable() {
		
		@Override
		public void run() {
			// TODO Auto-generated method stub
			System.out.println("hi heelo");
		}
	}).start();
    }
}
