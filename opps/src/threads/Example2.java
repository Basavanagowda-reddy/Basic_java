package threads;

//1. Lambda with Zero Parameters
//interface Zeroparm{
//	void display();
//	
//}


//Lambda Expression with Multiple Parameters
interface Mulparam{
	int operation(int a,int b);
}
public class Example2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Zeroparm zp=()->System.out.println("this is zeerparam lambda experssion");
//		zp.display();
		
		Mulparam add=(a,b)->a+b;
		Mulparam mul=(a,b)->a*b;
		
		System.out.println(add.operation(3, 5));
		System.out.println(mul.operation(4, 6));
	}

}
