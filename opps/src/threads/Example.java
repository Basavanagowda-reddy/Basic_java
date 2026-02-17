package threads;

class Threadex extends Thread{
	public void run() {
		System.out.println("thread clsss is running");
	}
}

class RunsExa implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("the runnable interfceis running");
	}
	
}
public class Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
                 Threadex t=new Threadex();
                 t.start();
                 t.run(); // Works fine
                 RunsExa ru=new RunsExa();
                 
                 Thread te=new Thread(ru);
                 te.start();
//                 te.start();// Throws exception
                 // Wait for both threads to complete
                 try {
                	 t.join();
                	 te.join();
                 }catch (InterruptedException e) {
					// TODO: handle exception
                	 e.printStackTrace();
				}
	}

}
