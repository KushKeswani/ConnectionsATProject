package Maps.Acronym;
import static java.lang.System.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class AcroRunner
{
	public static void main( String args[] ) throws FileNotFoundException
	{
		out.println("Part A: Acronyms to Expressions\n");

		Scanner file = new Scanner(new File("src/Maps/Acronym/acro.txt"));
		Acronyms acro = new Acronyms();

		int numEntries = Integer.parseInt(file.nextLine().trim());
		for (int i = 0; i < numEntries; i++)
			acro.putEntry(file.nextLine());

		out.println(acro);
		out.println();

		while (file.hasNextLine()) {
			String line = file.nextLine().trim();
			if (!line.isEmpty())
				out.println(acro.convert(line));
		}
		file.close();

		out.println("\nPart B: Expressions to Acronyms\n");

		Scanner file2 = new Scanner(new File("src/Maps/Acronym/Acronyms2.txt"));
		Acronyms acro2 = new Acronyms();

		int numEntries2 = Integer.parseInt(file2.nextLine().trim());
		for (int i = 0; i < numEntries2; i++)
			acro2.putEntry(file2.nextLine());

		out.println(acro2);
		out.println();

		while (file2.hasNextLine()) {
			String line = file2.nextLine().trim();
			if (!line.isEmpty())
				out.println(acro2.convertBack(line));
		}
		file2.close();
	}
}