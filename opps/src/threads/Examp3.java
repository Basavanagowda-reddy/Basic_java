package threads;

import java.util.ArrayList;

public class Examp3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> list=new ArrayList<Integer>();
		list.add(11);
		list.add(12);
		list.add(13);
		
		System.out.println("all Integers");
		list.forEach(n->System.out.println(n));
		 System.out.println("Even elements:");
	        list.forEach(n -> {
	            if (n % 2 == 0)
	                System.out.println(n);
	        });
	}

}
