package Unit1;
import static java.lang.System.*;

public class AtCounterRunner
{
	public static void main(String args[])
	{
		AtCounter dev = new AtCounter();
		
		int[][] testPositions = {{0, 0}, {2, 5}, {5, 0}, {9, 9}, {3, 9}};
		
		for (int[] pos : testPositions) {
			int count = dev.countAts(pos[0], pos[1]);
			System.out.println(pos[0] + " " + pos[1] + " has " + count + " @s connected.");
		}

		System.out.println("\n" + dev);
	}
}