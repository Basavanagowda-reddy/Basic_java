package opps;

class student{
	String name;
	int age;
	
	
	public student(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}




 
//	@Override
//	public String toString() {
//		return "student [name=" + name + ", age=" + age + "]";
//	}
	
	public student(student obj){
		this.name=obj.name;
		this.age=obj.age;
	}
//	
	
	
}

//copy os constructor
public class Construc1 {

	public static void main (String [] args) {
		// TODO Auto-generated method stub

	
		// TODO Auto-generated method stub

		student st=new student("ragu",5);
		System.out.println("student name: "+ st.name +
				" and age is :"+st.age);
		
		System.out.println();
		
		student st1=new student(st);
		
		System.out.println("copy of constructor");
		System.out.println(st1.age +":" + st1.name);
		System.out.println(st1.hashCode());
		System.out.println(st.equals(st1));
		System.out.println(st.getClass());
	}
	
	
	
}
