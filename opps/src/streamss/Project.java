package streamss;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Transcation{
	private int id;
	private int value;
	private String type;
	
	public Transcation(int id,int value,String type) {
		this.id=id;
		this.value=value;
		this.type=type;
	}
	public int getId() {
		return id;
		
	}
	public int getValue() {
		return value;
		
	}
	public String gettype() {
		return type;
	}
	
}

public class Project {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Transcation> trans=Arrays.asList(
				new Transcation(1, 293, "grocrey"),
				new Transcation(2, 253, "shpoping"),
				new Transcation(14, 2553, "gadgets"),
				new Transcation(12, 27, "grocrey"),
				new Transcation(10, 89, "grocrey")
				);
		
		List<Integer> transids=trans.stream().filter(t->t.gettype().equals("grocrey"))
                   .sorted(Comparator.comparing(Transcation::getValue).reversed()).map(Transcation::getId).collect(Collectors.toList());
		
		System.out.println(transids);
                   
	}

}
