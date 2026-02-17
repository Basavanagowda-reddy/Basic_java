package threads;

class MyThreads extends Thread {

    public MyThreads(String name){
        super(name); 
        
    }
    public void run() {
    	System.out.println(Thread.currentThread().getName() +" with priority "+ Thread.currentThread().getPriority());
    	
    }
    }


public class ThreadsPriority {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		MyThreads t1=new MyThreads("Thread -1");
		MyThreads t2=new MyThreads("Thread -2");
		MyThreads t3=new MyThreads("Thread -3");
		
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(7);
		t3.setPriority(Thread.MAX_PRIORITY);
		 t1.start();
	        t2.start();
	        t3.start();
		
	}

}
