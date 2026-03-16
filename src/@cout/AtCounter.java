package @cout;
import static java.lang.System.*;

public class AtCounter
{
   private String[][] atMat;

	public AtCounter()
	{
		//size the matrix
		//use nested loops to randomly load the matrix
		//you will need to use Math.random()
		atMat = new String[10][10];
		for (int r = 0; r < atMat.length; r++){
			for (int c = 0; c < atMat[r].length; c++){
				if (Math.random() < .5)
					atMat[r][c] = "@";
				else
					atMat[r][c] = "-";
			}
		}
	}

	public AtCounter(int r, int c)
{
atMat = new String[r][c];
		for (int i = 0; i < atMat.length; i++){
			for (int x = 0; x < atMat[i].length; x++){
				if (Math.random() < .5)
					atMat[i][x] = "@";
				else
					atMat[i][x] = "-";
			}
		}





}

	public int countAts(int r, int c)
	{
		//add in recursive code to count up the # of @s connected
		//start checking at spot [r,c]
		boolean[][] checked = new boolean[atMat.length][atMat[0].length];
		return countAtsHelper(r, c, checked);
	}
	
	private int countAtsHelper(int r, int c, boolean[][] checked)
	{
		if (r < 0 || r >= atMat.length || c < 0 || c >= atMat[0].length || 
			checked[r][c] || !atMat[r][c].equals("@")){
			return 0;
		}
		else {
			checked[r][c] = true;
			return 1 + countAtsHelper(r - 1, c, checked) + countAtsHelper(r + 1, c, checked) + 
				   countAtsHelper(r, c - 1, checked) + countAtsHelper(r, c + 1, checked);
		}
	}

	/*
	 *this method will return all values in the matrix
	 *this method should return a view of the matrix
	 *that looks like a matrix
	 */
	public String toString()
	{
		String str = "";
		for (int r = 0; r < atMat.length; r++){
			for (int c = 0; c < atMat[r].length; c++){
				str +=(atMat[r][c] + " ");
			}
			str += "\n";
		}
		

		return str;
	}
}