package threads;

import java.util.Arrays;
import java.util.List;

//Examples in Collections / Streams


public class Stream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names=Arrays.asList("Alice","Maxy","Marshal","charli");
		System.out.println("all names");
		names.forEach(name->System.out.println(name));
		
		//"\nNames starting with 'A':");
        System.out.println("\nNames starting with 'A':");

		  names.stream().filter(n->n.startsWith("A"))
		       .map(n->n.toUpperCase()).forEach(System.out::println);
		  //::
		  //java Method References are a shorthand way to refer to an existing method without invoking it
	}

}
