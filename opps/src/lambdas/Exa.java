package lambdas;

interface Add{
    
    int addition(int a, int b);
}
public class Exa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		  Add add = (a, b) -> a + b;
	        
	        int result = add.addition(10, 20);
	        System.out.println("Sum: " + result);
	}

}
