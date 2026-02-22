package opps;

//this is abstraction
abstract class Shape{
	String color;
	abstract double area();
	public abstract String toString();
	
	public Shape(String color) {
		System.out.println("this is constructor");
		this.color=color;
		
	}
	
	public String getcolr() {
		return color;
		
	}
	
}

class Table extends Shape{
	double length;
	
	public Table(String color,double lenght) {
		super(color);
		System.out.println("the circule of construcort");
		this.length=lenght;
	
	}
	double area() {
		return length*12;
	}
	
	public String toString() {
		return "name is: "+ color  +", lenght is: "+ area();
	}
	
}

public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Table t=new Table("red",7);
		
		System.out.println(t.toString());
				
		Table t1=new Table("yellow", 10);
		System.out.println(t1.toString());

	}

}
