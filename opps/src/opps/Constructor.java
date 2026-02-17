/**
 * 
 */
package opps;


public class Constructor {

	String name;
	int id;
//	public Constructor() {
//		System.out.println("hello enter sume data");
//	}
//	private Constructor() {
//		System.out.println("hello enter sume data");
//	}
	
	public Constructor(String name,int id) {
		this.name=name;
		this.id=id;
		
	}
	public void display() {
		System.out.println("name is :"+name);
	}
	
	public String toString() {
		return "neam is :" + name + "  id is "+id;
	}
	
	public static void dis() {
		System.out.println("heelo man");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Constructor con=new Constructor();
		Constructor con1=new Constructor("Ramesh",4656);
		System.out.println(con1);
		con1.display();
		Constructor.dis();
			
	}

}
