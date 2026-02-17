package exception;

public class Try_catch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] nums= {1,2,3,4};
		try {
			System.out.println(nums[5]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("exception caught: "+e);
		}
		finally {
			System.out.println("this block always excutes");
		}
		

	}

}
