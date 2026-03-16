package LinkedList.SECOND;

//� A+ Computer Science
// www.apluscompsci.com  

//java linked list example

import static java.lang.System.*;
import java.util.LinkedList;
import java.util.Collections;

public class LinkedListDemo
{
	public static void main(String args[])
	{
		Linkable node= new ListNode("10", null);
		out.println(node.getValue());
		out.println(node.getNext());
		
		ListNode x = new ListNode("Ishaan", null);

		ListNode y = new ListNode("Aditi",x);

		ListNode z = new ListNode("Adi",y);

		
		out.println(z.getValue());
		out.println(z.getNext().getNext().getValue());

		
		
		
		//using the ListNode object below
		//write a loop that traverses through and prints all the connected nodes
		ListNode temp= z;
		while (temp != null) {
			System.out.println(temp.getValue());
			temp = temp.getNext();
		}
	
		
		
			
		
		
		//using the ListNode object below
		//write a loop that finds the sum of all the connected nodes
		
			ListNode a= new ListNode(9,null);
			ListNode b = new ListNode(8,a);
			ListNode c = new ListNode(7,b);
			ListNode t = c;
			int sum = 0;
			while (t != null) {
					sum = sum + (int )t.getValue();		
						temp = t.getNext();

		}
		out.print(sum);

	}
}
