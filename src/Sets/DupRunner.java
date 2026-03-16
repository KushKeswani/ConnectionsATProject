package Sets;

import static java.lang.System.*;

public class DupRunner
{
	public static void main( String args[] )
	{
		String test1 = "a b c d e f g h a b c d e f g h i j k";
		String test2 = "one two three one two three six seven one two";
		String test3 = "1 2 3 4 5 1 2 3 4 5 1 2 3 4 5 6";
		
		out.println("Original List : " + test1);
		out.println("Uniques : " + UniquesDupes.getUniques(test1));
		out.println("Dupes : " + UniquesDupes.getDupes(test1));
		out.println();
		
		out.println("Original List : " + test2);
		out.println("Uniques : " + UniquesDupes.getUniques(test2));
		out.println("Dupes : " + UniquesDupes.getDupes(test2));
		out.println();
		
		out.println("Original List : " + test3);
		out.println("Uniques : " + UniquesDupes.getUniques(test3));
		out.println("Dupes : " + UniquesDupes.getDupes(test3));
	}
}