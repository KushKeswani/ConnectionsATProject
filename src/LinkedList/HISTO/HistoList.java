public class HistoList
{
   private HistoNode front;

	public HistoList( )
	{
		front = null;
	}


	public void addLetter(char let)
	{
		if(front == null)
		{
			front = new HistoNode(let, 1, null);
			return;
		}

		HistoNode current = front;
		while(current != null)
		{
			if(current.getLetter() == let)
			{
				current.setLetterCount(current.getLetterCount() + 1);
				return;
			}
			current = current.getNext();
		}

		front = new HistoNode(let, 1, front);
	}

	public void removeLetter(char let)
	{
		if(front == null)
		{
			return;
		}

		if(front.getLetter() == let)
		{
			if(front.getLetterCount() > 1)
			{
				front.setLetterCount(front.getLetterCount() - 1);
			}
			else
			{
				front = front.getNext();
			}
			return;
		}
		
		HistoNode prev = front;
		HistoNode current = front.getNext();

		while(current != null)
		{
			if(current.getLetter() == let)
			{
				int updatedCount = current.getLetterCount() - 1;
				if(updatedCount > 0)
				{
					current.setLetterCount(updatedCount);
				}
				else
				{
					prev.setNext(current.getNext());
				}
				return;
			}
			prev = current;
			current = current.getNext();
		}
		

	}



	//returns a string will all values from list
	public String toString()
	{
		String output = "";

		HistoNode current = front;
		while(current != null)
		{
			output += current.getLetter() + " - " + current.getLetterCount() + "\n";
			current = current.getNext();
		}

		return output;
	}
}
