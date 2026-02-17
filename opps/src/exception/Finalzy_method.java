package exception;

public class Finalzy_method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Final_finaly fg=new Final_finaly();
		System.out.println("Hashcode is: "+fg.hashCode());
		
		 // Making the object eligible for garbage collection
        fg = null;
        
        System.gc();
        
        try {
        	Thread.sleep(1000);
        }
        catch(InterruptedException e) {
        	e.printStackTrace();
        }

        System.out.println("End of the garbage collection");
    }
	 @Override protected void finalize() {
		 System.out.println("Called the finalize() method");
	 }
	}


