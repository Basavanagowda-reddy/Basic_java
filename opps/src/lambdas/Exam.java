package lambdas;

import java.util.Arrays;
import java.util.List;

//reference to an Instance Method of an Arbitrary Object
public class Exam {
	//className::instanceMethod
	public static void main(String[] args) {
		List<String> names=Arrays.asList("java", "spring", "microservice");
		names.stream().map(String::toUpperCase).forEach(System.out::println);//.map(s -> s.toUpperCase())
 
		//map(name -> name.toUpperCase())
	}
//Consumer<String> c = s -> System.out.println(s);

}
