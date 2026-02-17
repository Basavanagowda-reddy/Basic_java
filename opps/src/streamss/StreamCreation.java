package streamss;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamCreation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // 1. From a Collection
		List<String> lst=Arrays.asList("java","react","c++");
		Stream<String> str1=lst.stream();
        // 2. From an Array
		String[] arr= {"a","b","c","d"};
		Stream<String> str2=Arrays.stream(arr);
		
		  // 3. Using Stream.of()
		Stream<Integer> str3=Stream.of(1,2,3,4,5,6);
		
        // 4. Infinite Stream (limit to avoid infinite loop)

		Stream<Integer> str4=Stream.iterate(5, n ->n+2).limit(5);
		str4.forEach(System.out::println);

	}

}
