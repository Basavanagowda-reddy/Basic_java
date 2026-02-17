package opps;


//class and objects
public class Dog {

	String name;
	String color;
	int age;
	
	public  Dog() {
		
		name="red";
		color="rose";
		age=90;
		System.out.println("please upload some data");
	}
//	public Dog(String name,String color,int age) {
//		this.name=name;
//		this.color=color;
//		this.age=age;
//		
//	}
	
//	public void setName(String name) {
//		this.name = name;
//	}


//	public void setColor(String color) {
//		this.color = color;
//	}
//
//
//	public void setAge(int age) {
//		this.age = age;
//	}
//
//	
//	public String getName() {
//		return name;
//	}
//
//
//	public String getColor() {
//		return "color is " +color;
//	}
//
//
//	public String getAge() {
//		return  "age is :"+ age;
//	}
//	




//
//	public String toString() {
//		return "name is :"+ name +",color is:"+ color+ ",age is: "+age;
//		
//	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    System.out.println("hello java");
//    Dog obj=new Dog("raju","black",5)
  Dog obj=new Dog(); 
    System.out.println(obj.age);
//    System.out.println(obj.getAge(8));
//    obj.setAge(10);
//    System.out.println("the dog age is :"+obj.getAge());
	}

}
