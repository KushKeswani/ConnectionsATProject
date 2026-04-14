package Project;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class WordTester
{
	public static void main(String[] args) throws FileNotFoundException
	{
		Scanner file = new Scanner(new File("src/Project/words.txt"));
		int n = file.nextInt();
		file.nextLine();

		HashTable table = new HashTable();
		for (int i = 0; i < n; i++) {
			String line = file.nextLine().trim();
			table.add(new Word(line));
		}
		file.close();

		System.out.print(table.toString());
	}
}
