package streamss;

import java.util.Arrays;
import java.util.List;

public class StreamIntermediate{

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>  nums=Arrays.asList(2,3,4,5,67,7,4,40,30,30,67);
		
		nums.stream().filter(n->n>3)
		.map(n->n*2)
		.distinct()
		.sorted()
		.skip(1)
        .forEach(System.out::println);
		

	}

}
