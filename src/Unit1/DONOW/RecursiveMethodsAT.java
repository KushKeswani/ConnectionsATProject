package DONOW;
//Name: Kush Keswani
//Project Name: RecursiveMeathodsAT
//Date:9/17/25
//Project Description: recursive meathods
public class RecursiveMethodsAT {

	/**
	 * 1. Recursively find and return 
	 * the product of the first y whole numbers.
	 * 
	 * @param y
	 * @return  y! as a long integer
	 * 
	 * @
	 */
	 public static long factorial(int y) {
		 if (y <= 1) {
			 return 1;
		 } else {
			 return y * factorial(y - 1);
		 }
	 }

	/**
	 * 2. Recursively find and return 
	 * the sum of the first y whole numbers.
	 * 
	 * @param y
	 * @return sum as an int
	 */
	public static int sumInt(int y)

	{
		if (y == 1 ){
			return 1;
		 }
		 else 
		 return y + sumInt(y-1);
	}


	/**
	 * 3. Recursively finds the value of 2 to the yth power
	 * @param y
	 * @return 2^y as a long integer
	 */
	public static long powerOfTwo(int y)

	{
		if (y == 0 ){
			return 1;
		 }
		 else 
		 return 2 * powerOfTwo(y-1);
	}

	/**
	 * 4. Recursively find the nth term of the Fibonacci Sequence
	 * 1,1,2,3,5,8,13.......
	 * 
	 * @param n
	 * @return nth term as an int
	 */
	public static int fib(int n)
	{
		if (n == 1 || n == 2){
			return 1;
		 }
		 else 
		 return fib(n-1) + fib(n-2);
	}
	
	/**
	 * 5. Recursively finds and returns the sum of the digits of n
	 * @param n
	 * @return
	 */
	public static int sumDigits(int n) {
		if (n < 10){
			return n;
		 }
		 else 
		 return (n % 10) + sumDigits(n / 10);
	}
	
	/**
	 * 6. Recursively find and return the reverse of a String s
	 * @param s
	 * @return the reverse of s
	 */
	public static String reverse(String s) {
		if (s.length() == 1){
			return s;
		 }
		 else 
		 return s.charAt(s.length() - 1) + reverse(s.substring(0, s.length() - 1));
	}	
	
	/**
	 * 7. Recursively the sum of the first y terms of the binary series. 
	 * 1/2 + 1/4 + 1/8+ ...
	 * @param y the number of terms of the sequence
	 * @return the sum of y terms as a double 
	 */

	public static double binarySeries(int y){
		if (y == 0){
			return 0;
		 }
		 else 
		 return (1.0 / Math.pow(2, y)) + binarySeries(y - 1);
	}
	
	/**
	 * 8. Recursively finds the maximum element of an array
	 * @param arr
	 * @return   the maximum element in the array
	 */
	public static int maxValue(int[] arr) {
		return maxValueHelper(arr, arr.length - 1);
	}
	public static int maxValueHelper(int[] arr, int idx) {
		if (idx == 0) {
			return arr[0];
		} else {
			return Math.max(arr[idx], maxValueHelper(arr, idx - 1));
		}
	}


	/**
	 * 9. Recursively finds the sum element of an int array
	 * @param arr
	 * @return   the sum of the elements in the array
	 */
	
	public static int findSum(int[] a) {
		return findSumHelper(a, a.length - 1);

	}
	public static int findSumHelper(int[] a, int idx) {
		if (idx == 0) 
			return a[0];
		 else 
			return a[idx] + findSumHelper(a, idx - 1);
		
	}
	
	/**
	 * 10. Recursively finds the index number of lookFor in an array
	 * @param arr
	 * @return   the index number of lookFor.   -1 if not found
	 */
	public static int search(int[] arr, int lookFor) {
		return searchHelper(arr, lookFor, arr.length - 1);


	}
	public static int searchHelper(int[] arr, int lookFor, int idx) {
		if (idx < 0) {
			return -1;
		} else if (arr[idx] == lookFor) {
			return idx;
		} else {
			return searchHelper(arr, lookFor, idx - 1);
		}
	}
	
/**
	 * 11. Recursively finds and returns the sum of a 2DIM array
	 * @param array
	 * @return   sum as an int
	 */
	
	public static int sumOfArray(int[][] array) {
		return sumOfArrayHelper(array, array.length - 1, array[0].length - 1);
	}
	public static int sumOfArrayHelper(int[][] array,int row,int col) {
		if (row < 0) {
			return 0;
		} else if (col < 0) {
			return sumOfArrayHelper(array, row - 1, array[0].length - 1);
		} else {
			return array[row][col] + sumOfArrayHelper(array, row, col - 1);
		}
	}

/**
	 * 12. recursively fills a 2Dim array with the chararacter c
	 * @param array
	 * @param c
	 */
	public static void fillArray2(char[][] array, char c) {
		fillArray2Helper(array, c, array.length - 1, array[0].length - 1);
		
	}
	public static void fillArray2Helper(char[][] array, char c, int row, int col) {
		if (row < 0) {
			return;
		} else if (col < 0) {
			fillArray2Helper(array, c, row - 1, array[0].length - 1);
		} else {
			array[row][col] = c;
			fillArray2Helper(array, c, row, col - 1);
		}
	}

public static void main(String[] args) {
		

		System.out.println(" 20! "+ factorial(20));
		
		System.out.println("Sum of first 16 Positive integers: " + sumInt(16));
		
		System.out.println("2^12: "+ powerOfTwo(12));
		System.out.println("12th Fibonacci number: " + fib(12));
		System.out.println("Digit Sum of 12345: " + sumDigits(12345));
		System.out.println("STRING reversed: " + reverse("STRING"));
		System.out.println("Sum of 5 terms of binary Series: "+ binarySeries(4));
		int[] x = { 1, 22, 133, 34, 56, 62, 79 };
		//System.out.println();
		System.out.println("MaxValue: " +maxValue(x));
		System.out.println("Sum: " + findSum(x));
		System.out.println("Search for 111: " + search(x,111));
		System.out.println("Search for 79: " + search(x,79));
int[][] y = { { 1, 2 }, { 3, 4 }, { 5, 6 } };
		System.out.println("Sum of 2Dim array: " + sumOfArray(y));
		char[][] b = new char[5][19];
		fillArray2(b, '@');
		for (char[] r : b) {
			for (char c : r)
				System.out.print(c);
			System.out.println();
		}
}
}

