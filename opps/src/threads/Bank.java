package threads;
//process Synchronization
//Process Synchronization is a technique used to coordinate the execution of multiple processes. It ensures that the shared resources are safe and in order.
class BankAccount{
	private int bal=10000;
	
	public synchronized void Deposit(int amount) {
		bal=bal+amount;
      
        System.out.println("Deposited: " + amount
                           + ", Balance: " + bal);
    }
	
	public synchronized void withDraw(int amount) {
		if(bal>=amount) {
			bal=bal-amount;
	          System.out.println("Deposited: " + amount
	                           + ", Balance: " + bal);
	    }
		
	else {
        System.out.println(
                "Insufficient balance to withdraw: " + amount);
        }
	}
		public int getbal() {
			return bal;
		}
	
}        
	
public class Bank {
	public static void main(String[] args) {
		BankAccount acc=new BankAccount();
		
		
        // Thread 1 to deposit money into the account

		Thread t1=new Thread(()->{
			for(int i=0;i<3;i++) {
				acc.Deposit(300);
				try {
					Thread.sleep(60);
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
        // Thread 2 to withdraw money from the account

		Thread t2=new Thread(()->{
			for(int i=0;i<3;i++) {
				acc.withDraw(300);
				try {
					Thread.sleep(150);
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		t1.start();
		t2.start();
		 try {
	            t1.join();
	            t2.join();
	        }
	        catch (InterruptedException e) {
	            e.printStackTrace();
	        }
            System.out.println(acc.getbal());
	}}

