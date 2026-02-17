package opps;

import java.lang.Cloneable;
class A implements Cloneable{
	int i;
	public A(int i) {
		this.i=i;
	}
    // Overriding clone() method by simply calling Object class clone() method.
protected Object clone() throws CloneNotSupportedException{
	return super.clone();
	
}
}

public class Cloneabl {

	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
      {
    	   A a=new A(20);
    	   A b=(A)a.clone();
    	   System.out.println(b.i);
       }
	}

}

//Cloneable interface is a marker interface in java.lang that allows an object to be cloned using Object.clone(). If a class does not implement Cloneable, calling clone() on its object throws CloneNotSupportedException