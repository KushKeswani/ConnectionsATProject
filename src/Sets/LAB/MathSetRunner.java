package Sets.LAB;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class MathSetRunner
{
	public static void main(String args[]) throws IOException
	{
		Scanner file = new Scanner(new File("mathsetdata.txt"));

		while (file.hasNextLine())
		{
			String line1 = file.nextLine();
			String line2 = file.hasNextLine() ? file.nextLine() : "";
			if (line1.trim().isEmpty() && line2.trim().isEmpty())
				continue;

			MathSet ms = new MathSet(line1, line2);

			out.println(ms);
			out.println("union - " + ms.union());
			out.println("intersection - " + ms.intersection());
			out.println("difference A-B - " + ms.differenceAMinusB());
			out.println("difference B-A - " + ms.differenceBMinusA());
			out.println("symmetric difference - " + ms.symmetricDifference());
			out.println();
		}
		file.close();
	}
}
