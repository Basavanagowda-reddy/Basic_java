package threads;


//class Mythreads implements Runnable{
//	public void run() {
//		for(int i=1;i<100;i++) {
//		System.out.println("hi i am ruunable calss");
//	}}
//}
public class Runnables {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           
		Runnable nr= ()->{
			System.out.println("hi heelo i am there");
		};
		
		 // initializing Thread Object
		Thread t=new Thread(nr);
		t.start();
				
		
	}

}
