package threads;



public class Sleeping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        // use throws keyword followed by exception
      	// name for throwing the exception
        
        Runnable r1=()->{
        	try {
				for(int i=0;i<40;i++) {
					Thread.sleep(100);
					 // method will sleep the thread
					System.out.println("hi");
				}
			} catch (Exception e) {
				// TODO: handle exception
				System.out.println("excption is handeld: "+e.getMessage());
			} 
        		
        	
        };
        
        Runnable r2=()->{
        	try {
				for(int i=0;i<40;i++) {
					Thread.sleep(100);
					 // method will sleep the thread
					System.out.println("hell0");
				}
			} catch (Exception e) {
				// TODO: handle exception
				System.out.println("excption is handeld: "+e.getMessage());
			} 
        		
        	
        };
        
        Thread t=new Thread(r1);
        t.start();
        
        Thread t2=new Thread(r2);
        t2.start();
        
        try {
       	 t.join();
       	 t2.join();
        }catch (InterruptedException e) {
			// TODO: handle exception
       	 e.printStackTrace();
		}
        
	}

}
