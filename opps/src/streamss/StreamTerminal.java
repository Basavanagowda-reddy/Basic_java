package streamss;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamTerminal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List< String> names=Arrays.asList("rajr","megen","swathi","priya","megen","swathi","rames");
        // Collect into Set (removes duplicates)
        Set<String> unqnaems=names.stream().collect(Collectors.toSet());
        System.out.println(unqnaems);
        
        // Count names starting with 'R'
        long count=names.stream().filter(n->n.startsWith("r")).count();
        System.out.println("Names starting with R: " + count);

        // Reduce (concatenate names)
        String result = names.stream().reduce("", (a, b) -> a + b + " ");
        System.out.println(result);


	}

}
