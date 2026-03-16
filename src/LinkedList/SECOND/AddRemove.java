package LinkedList.SECOND;

//� A+ Computer Science
// www.apluscompsci.com  

//Linked List remove program

import static java.lang.System.*;

public class AddRemove{
	public static void main( String args[] )
	{
		TheList list = new TheList();
		list.add(11);
		list.add(4);
		list.add(13);
		list.add(3);
		System.out.println(list.contains(11));
		System.out.println(list.contains(0));
		System.out.println(list);	//outs 3 13 4 11
		list.remove(4);
		System.out.println(list);  //outs 3 13 11
		list.remove(13);
		System.out.println(list);  //outs 3 11
		list.remove(11);
		System.out.println(list);  //outs 3
		list.remove(3);
		System.out.println(list);  //outs nothing 
		list.remove(5);
		System.out.println(list);  //outs nothing 							
	}
}

