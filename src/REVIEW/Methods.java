//Name: Kush Keswani
//Project Name: Reviewing Meathods
//Date:9/10/2025
//Project Description: do things

package REVIEW;
import java.util.ArrayList;
import java.util.Random;
import java.util.Arrays;

public class Methods {

	/*
	 *  1.  This method will return a random integer 9, 10, 11, or 12 (9 to 12 inclusive)
	 */
	public static int getRandomClass() {
return (int) (Math.random() * 4) + 9;


			
}

	/*
	 *  2. This method will return a full name separated by a space (first last)
	 * and return it in the form of last, first getFormalName("Thomas Connolly")
	 * ====> Connolly, Thomas
	 */
	public static String getFormalName(String fullName) {
		int index =0;
		 for(index=0; index < fullName.length(); index++) {
			 if(fullName.charAt(index) == ' ') {
				 break;
			 }
		 }
		 String first = fullName.substring(0, index);
		 String last = fullName.substring(index + 1);
		 return last + ", " + first;
	}

	/*
	 *  3. This will return a new word that is the reverse. reverse("KNIGHTS") ====>
	 * STHGINK
	 */
	public static String reverse(String name) {
		String rev = "";
		for(int i = name.length() - 1; i >= 0; i--) {
			rev += name.charAt(i);
		}
		return rev;
}

	
	
	/*
	 * 4. Test integer n for prime or not prime precondition n>=2
	 */
	public static boolean isPrime(int n) {
		for(int i = 2; i <= Math.sqrt(n); i++) {
			if(n % i == 0) {
				return false;
			}
		}
		return true;		
		

			
}

	/*  5. Calculates the sum of the digits of int n */
	public static int sumDigits(int n) {
		int sum = 0;
		while(n > 0) {
			sum += n % 10;
			n /= 10;
		}
		return sum;
			
}

	/*  6.This method prints a rowXcol matrix of asterisks */
	public static void matrix(int row, int col) {
		for(int r = 0; r < row; r++) {
			for(int c = 0; c < col; c++) {
				System.out.print("* ");
			}
			System.out.println();
		}
}

	/*  7.Find and return the maximum value in the int array numbers */
	public static int getMax(int[] numbers) {
		int max = numbers[0];
		for(int i = 1; i < numbers.length; i++) {
			if(numbers[i] > max) {
				max = numbers[i];
			}
		}
		return max;
			
}

	/*
	 *  8. Determine if every element in the int array numbers is positive. Return
	 * True/False
	 */
	public static boolean allPositive(int[] numbers) {
		for(int num : numbers) {
			if(num <= 0) {
				return false;
			}
		}
		return true;
}

	/*
	 *  9. An int array []salary contains the integer salary of all employees. Write a
	 * method that calculates the average salary.
	 */

	public static double avgSal(int[] salary) {
		int sum = 0;
		for(int sal : salary) {
			sum += sal;
		}
		return (double) sum / salary.length;

			
}

	

	/**
	 * 10. This method will determine if an array of Strings (words[]) is in
	 * alphabetical order. Return true/false. isAlphabetical(words) {apple,banana,
	 * strawberry} ====> true {lime, cherry, lemon} ====> false
	 */

	public static boolean isAlphabetical(String[] words) {
		for(int x=0; x<words.length;x++) {
			if(x>0 && words[x].compareTo(words[x-1])<0) {
				return false;
			}
			 
		}
		return true;
}

	/* 11. returns the average of the integers in ArrayList data */
	public static double getAverage(ArrayList<Integer> data) {
		int sum = 0;
		for(int num : data) {
			sum += num;
		}
		return (double) sum / data.size();
			
}
	
	/**
	 *  12. An ArrayList words contains strings that are ordered alphabetically. 
	 * Add the String ins to the list in the correct position
	 */
	public static void insertion(ArrayList<String> words, String ins) {
		int index = 0;
		while(index < words.size() && words.get(index).compareTo(ins) < 0) {
			index++;
		}
		//need a precondition that will check if index is the last index then we will just regular add it tot eh end 
	
		words.add(index, ins);
}

	

	


	// 13.  Return minimum value of an ArrayList of Integers
	public static int getMin(ArrayList<Integer> numbers) {
		int min = numbers.get(0);
		for(int num : numbers) {
			if(num < min) {
				min = num;
			}
		}
		return min;

	}

	// 14. Return a new ArrayList that contains only the positive numbers from numbers.
	public static ArrayList<Integer> removeNegatives(ArrayList<Integer> numbers) {
		ArrayList<Integer> positives = new ArrayList<>();
		for(int num : numbers) {
			if(num > 0) {
				positives.add(num);
			}
		}
		return positives;
			
}

	// 15. This method will return one Array of Strings that contain all of the Strings
	// from ArrayList one followed by all of the Strings from ArrayList two
	// The Lists might be different sizes

	public static String[] append(ArrayList<String> one, ArrayList<String> two) {
		String[] combined = new String[one.size() + two.size()];
		int index = 0;
		for(String str : one) {
			combined[index++] = str;
		}
		for(String str : two) {
			combined[index++] = str;
		}
		return combined;
			
}

	
	// 16. Calculate and return the the average of a 2Dim Array
	public static double average(int[][] numbers) {
		int sum = 0;
		int count = 0;
		for(int i = 0; i < numbers.length; i++) {
			for(int j = 0; j < numbers[i].length; j++) {
				sum += numbers[i][j];
				count++;
			}
		}
		if (count == 0) return 0.0;
		return (double) sum / count;
	}

			


	// 17.  Find and return the the minimum value of a 2Dim Array
	public static int minimum(int[][] numbers) {
		int min = numbers[0][0];
		for(int i = 0; i < numbers.length; i++) {
			for(int j = 0; j < numbers[i].length; j++) {
				if(numbers[i][j] < min) {
					min = numbers[i][j];
				}
			}
		}
		return min;

		
	}

	// 18. Create an 2Dim array with random numbers 0-100 (include 0 and 100)
	// the dimensions of the array will be rows x cols
	public static int[][] getRandomArray(int rows, int cols) {
		int[][] array = new int[rows][cols];
		for(int i = 0; i < rows; i++) {
			for(int j = 0; j < cols; j++) {
				array[i][j] = (int)(Math.random() * 101); 
			}
		}
		return array;
			
}

	

	// 19. returns a one dimensional array of strings from words that are
	// more than 5 letters
	public static String[] vocab(String[][] words) {
		 
		ArrayList<String> longWords = new ArrayList<>();
		for(int i = 0; i < words.length; i++) {
			for(int j = 0; j < words[i].length; j++) {
				if(words[i][j].length() > 5) {
					longWords.add(words[i][j]);
				}
			}
		}
		return longWords.toArray(new String[0]);
		
}
// my meathod cuz i hate arrays im an arraysict 
public static String iHateArrays(String[] arr) {
	return Arrays.toString(arr);

}

	
	public static void main(String[] args) {

		System.out.println(isPrime(29));
		System.out.println(sumDigits(12345));
		matrix(4, 5);
		int[] nums = {3, 5, 7, 2, 8};
		System.out.println(getMax(nums));
		System.out.println(allPositive(nums));
		System.out.println(avgSal(nums));
		String[] wds = {"apple", "banana", "strawberry"};
		System.out.println(isAlphabetical(wds));
		ArrayList<Integer> list = new ArrayList<>();
		list.add(3);
		list.add(5);
		list.add(7);
		System.out.println(getAverage(list));
		ArrayList<String> words = new ArrayList<>();
		words.add("apple");
		words.add("banana");
		insertion(words, "cherry");
		System.out.println(words);
		System.out.println(getMin(list));
		list.add(-1);
		list.add(-5435);
		System.out.println(removeNegatives(list));
		ArrayList<String> one = new ArrayList<>();
		one.add("apple");
		one.add("banana");
		ArrayList<String> two = new ArrayList<>();
		two.add("cherry");
		two.add("date");
		two.add("fig");
		String[] combined = append(one, two);
		System.out.println(Arrays.deepToString(combined));
		int[][] twoD = {
				{3, 5, 7},
				{2, 8, 10, 12},
				{4, 6}
		};
		System.out.println(average(twoD));
		System.out.println(minimum(twoD));
		int[][] randArray = getRandomArray(3, 4);
		System.out.println(Arrays.toString(randArray));
		String[][] vocabList = {
				{"apple", "banana", "cherry"},
				{"strawberry", "blueberry", "kiwi"},
				{"watermelon", "grape", "fig"}
		};
		String[] longWords = vocab(vocabList);
		System.out.println(Arrays.toString(longWords));



            


	


	

}

}


