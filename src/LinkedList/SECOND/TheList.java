package LinkedList.SECOND;


class TheList
{
   private ListNode front;
   
   public void add(int value)
   {
   	front = new ListNode(value, front);
   	
   	
   }

	/*
	 * remove will remove the 1st occurrence of value
	 * remove will not remove multiple occurrences of value
	 */
   public void remove(int value)
   {
   	ListNode temp = front;
   	ListNode prev = front;

   	
   	if(front==null){
System.out.println("List is empty");
   		return;
   }
   	if(front.getValue().equals(value)) {
   		front=front.getNext();
   		return;
   	}
   		while(temp != null)
   	   	{
   	   		if(temp.getValue().equals(value))
   	   		{
   	   			prev.setNext(temp.getNext());
   	   			return;
   	   		}
   	   		prev = temp;
   	   		temp = temp.getNext();
   	   	}
   	System.out.println("Element does not exist");
   		
		//write the code for method remove
			//check for null
			//check for 1st node
			//process remaining nodes

 	
   }
   
   public boolean contains(int x)
   {

		//write the code to search for obj
	   ListNode i= front;
	   while(i!=null) {
		   if(i.getValue().equals(x))
			   return true;
		   i=i.getNext();
	   }


   	return false;	
   }

   
   public String toString()
   {
   	String list = "";
   	ListNode i= front;
	   while(i!=null) {
		   list+=i.getValue()+" ";
		   i=i.getNext();
	   }
   		
   	return list;
   }
}

