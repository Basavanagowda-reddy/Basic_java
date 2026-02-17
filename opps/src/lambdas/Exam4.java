package lambdas;

import java.util.function.Supplier;

//ClassName::new

class Student{
	Student(){
		System.out.println("this is student obj");
	}
}
public class Exam4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Supplier<Student> suplier= Student::new;
		suplier.get();
		//Supplier<Student> supplier = () -> new Student();
	}
	//Supplier<Student> is a functional interface with get() method.
	//Supplier<Student> supplier = () -> new Student();

}
