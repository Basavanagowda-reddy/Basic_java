package streamss;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class SequentialStreamDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        List<String> names = Arrays.asList("A", "B", "C", "D");
        names.stream().forEach(System.out::println);
        //executes sequentially
        
        
        //4.4 Primitive StreamsIntStream -> for int values
//        LongStream -> for long values
     //   DoubleStream -> for double values
        IntStream.range(1, 10).forEach(System.out::println);
	}

}
