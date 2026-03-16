package Unit4Stacks.ThreeProblemStack;

import java.util.Scanner;
import java.util.Stack;
// Print Digits

// Your first task is to break a number into its individual digits, for example, to turn 1729 into 1, 7, 2, and 9. It is easy to get the last digit of a number n as n % 10. But that gets the numbers in reverse order. Solve this problem with a stack. Your program should ask the user for an integer, then print its digits separated by spaces.





// Reverse Sentences

// Use a stack to reverse the words of a sentence. Keep reading words until you have a word that ends in a period, adding them onto a stack. When you have a word with a period, pop the words off and print them. Stop when there are no more words in the input. For example, you should turn the input
// Mary had a little lamb. Its fleece was white as snow.
// into
// Lamb little a had mary. Snow as white was fleece its.
// Pay attention to capitalization and the placement of the period.





// Driveway

// A homeowner rents out parking spaces in a driveway during special events. The driveway is a “last-in, first-out” stack. Of course, when a car owner retrieves a vehicle that wasn’t the last one in, the cars blocking it must temporarily move to the street so that the requested vehicle can leave. Write a program that models this behavior, using one stack for the driveway and one stack for the street. Use integers as license plate numbers. 
// Positive numbers add a car, negative numbers remove a car, zero stops the simulation. 
// (For example entering 5 adds a new car and entering -5 removes that car regardless of where it is)
// Print out the stack after each operation is complete.

public class threeproblemstack {
	public static void main(String[] args) {
		Scanner kb = new Scanner(System.in);
			System.out.print("Enter an integer: ");
			if (!kb.hasNextInt()) {
				System.out.println("Not a valid integer.");
				return;
			}

			int input = kb.nextInt();
			if (input < 0) {
				System.out.println("Please enter a integer.");
				return;
			}
			int value = input;

			Stack<Integer> digits = new Stack<>();
			if (value == 0) {
				digits.push(0);
			} else {
				while (value > 0) {
					digits.push(value % 10);
					value /= 10;
				}
			}

			while (!digits.isEmpty()) {
				System.out.print(digits.pop());
				if (!digits.isEmpty()) {
					System.out.print(" ");
				}
			}
			System.out.println();

			kb.nextLine(); 

			System.out.println("Enter sentences (blank line to stop):");
			Stack<String> words = new Stack<>();
			while (true) {
				String line = kb.nextLine();
				if (line.isEmpty()) {
					break;
				}

				Scanner lineScanner = new Scanner(line);
				while (lineScanner.hasNext()) {
					String word = lineScanner.next();
					boolean endsSentence = word.endsWith(".");
					if (endsSentence) {
						word = word.substring(0, word.length() - 1);
					}
					words.push(word);

					if (endsSentence) {
						boolean firstWord = true;
						while (!words.isEmpty()) {
							String next = words.pop();
							boolean lastWord = words.isEmpty();
							if (firstWord) {
								next = capitalize(next);
								firstWord = false;
							} else {
								next = next.toLowerCase();
							}

							if (lastWord) {
								System.out.print(next + ".");
							} else {
								System.out.print(next + " ");
							}
						}
						System.out.println();
					}
				}
				lineScanner.close();
			}

			System.out.println("Parking simulation (positive add, negative remove, 0 to stop):");
			Stack<Integer> driveway = new Stack<>();
			Stack<Integer> street = new Stack<>();
			while (kb.hasNextInt()) {
				int plate = kb.nextInt();
				if (plate == 0) {
					break;
				}

				if (plate > 0) {
					if (driveway.contains(plate)) {
						System.out.println("Car " + plate + " is already in the driveway.");
					} else {
						driveway.push(plate);
						System.out.println("Added " + plate);
					}
				} else {
					int target = Math.abs(plate);
					boolean found = false;
					while (!driveway.isEmpty() && driveway.peek() != target) {
						street.push(driveway.pop());
					}
					if (!driveway.isEmpty() && driveway.peek() == target) {
						driveway.pop();
						found = true;
						System.out.println("Removed " + target);
					}

					while (!street.isEmpty()) {
						driveway.push(street.pop());
					}

					if (!found) {
						System.out.println("Car " + target + " not found.");
					}
				}

				System.out.println("Driveway: " + driveway);
			}
		









	}

	public static String capitalize(String word) {
		if (word == null || word.isEmpty()) {
			return word;
		}
		return word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
	}
}
