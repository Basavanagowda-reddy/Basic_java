package opps;

interface Shapes{
	double calculatesSize();
}

class Circle implements Shapes{
	double radius;
	
	 public Circle (double radius) {
		 this.radius=radius;
	 }
	 public double calculatesSize() {
		 return Math.PI*radius*radius;
	 }
}

 class Triangle implements Shapes{
	 int lgh;
	 int wdt;
	 
	 public Triangle(int lgh,int wdt) {
		 this.lgh=lgh;;
		 this.wdt=wdt;
	 }

	@Override
	public double calculatesSize() {
		// TODO Auto-generated method stub
		return  lgh*wdt;
	}
	 
	 
 }

public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle c1=new Circle(5);
		System.out.println("the area of traingle: "+c1.calculatesSize());
		
		Triangle t1=new Triangle(6, 5);
		System.out.println("the size of taingle: "+t1.calculatesSize());

	}

}
