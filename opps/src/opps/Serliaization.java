//package opps;
//
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.io.ObjectInputStream;
//import java.io.ObjectOutputStream;
//import java.io.Serializable;
//
//class A implements Serializable{
//	int i;
//	String s;
//	public A(int i,String s) {
//		this.i=i;
//		this.s=s;
//		
//	}
//}
//public class Serliaization {
//
//	public static void main(String[] args) throws IOException, ClassNotFoundException  {
//		// TODO Auto-generated method stub
//          A a=new A(20,"Geeksforseeks");
//          
//          //serializing 'a'
//          FileOutputStream fos=new FileOutputStream("xyz.txt");
//          ObjectOutputStream oos=new ObjectOutputStream(fos);
//          oos.writeObject(a);
//          
//          // De-serializing 'a'
//          FileInputStream fis=new FileInputStream("xyz.txt");
//          ObjectInputStream ois=new ObjectInputStream(fis);
//          A b=(A) ois.readObject();
//          
//          System.out.println(b.i +" "+b.s);
//          oos.close();
//          ois.close();
//          
//	}
//
//}
