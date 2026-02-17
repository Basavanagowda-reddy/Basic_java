package threads;

import java.util.Arrays;
import java.util.List;

//Reference to an Instance Method of a Particular Object


class Printer{
	void print(String s) {
		System.out.println(s);
	}
}
public class Examp5 {
	//objectReference::instanceMethod

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Printer p=new Printer();
		List<String> data=Arrays.asList("java","spring","boot");
		data.forEach(p::print);
		//data.forEach(s -> printer.print(s));
	}

}
