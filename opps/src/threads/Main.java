package threads;

class Counter{
	private int c=0;
	
	//Synchronized Methods
//	public synchronized void inc() {
//		c++;
//	}

	//public synchronized int get() {
	//	return c;
	
	
	
	//Synchronized Blocks
	public void inc() {
		  // Synchronize only this block
		synchronized (this) {
			c++;
		}}
		public int get() 
		{ return c; }
	
	
}


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Counter cn=new Counter();
		Thread t1=new Thread(() ->{
			 for (int i = 0; i < 1000; i++)
	                cn.inc();
		}
		);
		
		Thread t2=new Thread(() ->{
			 for (int i = 0; i < 1000; i++)
	                cn.inc();
		});
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		}catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
        System.out.println("Counter: " + cn.get());

		
	}

}
