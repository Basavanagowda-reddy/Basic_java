package threads;

import java.util.Arrays;
import java.util.*;

//ClassName::methodName
//objectReference::methodName
//ClassName::new

//class Mathutil{
//	static void rec(int n) {
//		System.out.println(n*n);
//	}
//	
//}
public class Examp4 {
	public static void main(String[] args) {
 List<Integer> list=Arrays.asList(2,5);
 list.forEach(Mathutil::rec);
 //list.forEach(n -> MathUtil.rec(n));
	
}}
class Mathutil{
	static void rec(int n) {
		System.out.println(n*n);
	}
	
}
