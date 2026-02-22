package collections_linkedlist;

//this is small program

class Node{
	int data;
	Node next;
	
	Node(int new_node){
		this.data=new_node;
		this.next=null;
	}
}
public class Linked_list {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Node head=new Node(10);
		
		head.next=new Node(20);
		
		head.next.next=new Node(30);
		
		head.next.next.next=new Node(40);
		
		Node temp=head;
		while(temp !=null) {
			System.out.println(temp.data+" ");
			temp =temp.next;
		}

	}

}
