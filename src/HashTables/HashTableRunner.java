package HashTables;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Scanner;
import static java.lang.System.*;

public class HashTableRunner
{
  public static void main ( String[] args ) throws Exception
  {
			HashTable table = new HashTable();
			InputStream in = HashTableRunner.class.getResourceAsStream("numbers.txt");
			Scanner file = new Scanner(in != null ? in : new FileInputStream(new File("src/HashTables/numbers.txt")));
			int count = file.nextInt();
			for (int i = 0; i < count; i++) {
				table.add(new Number(file.nextInt()));
			}
			file.close();
			out.println(table);
  }
}
