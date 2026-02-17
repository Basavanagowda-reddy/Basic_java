package opps;

class Outer{
	interface Inner{
		void disp();
		
		interface Innerrr{
			void msg();

		}
	}
}

class Nst implements Outer.Inner,Outer.Inner.Innerrr{
	public void disp() {
		System.out.println("hello from nested Interface inside a class");
	}
	public void msg() {
		System.out.println("hi");
	}
}

public class Nestednterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Outer.Inner obj1= new Nst();
    obj1.disp();
    Outer.Inner.Innerrr obj2=new Nst();
    
    
    obj2.msg();
    
    Nst n = new Nst();
    n.disp();
    n.msg();
    
	}

}
