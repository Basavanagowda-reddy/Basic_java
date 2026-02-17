package lambdas;


interface  Runnable {
	
	 void abstractFun(int x);
	 
	 default void normal() {
		System.out.println("hello");
	}
}
public class FuncInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   
		Runnable r=  x -> System.out.println(2*x);
		r.abstractFun(5);
			r.normal();
		
	}

}
