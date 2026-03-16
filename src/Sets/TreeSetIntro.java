package Sets;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetIntro {
	public static void main(String args[]) {
		
		//Try adding additional elements to both sets and change the order you add them
		//Try to determine how the values are ordered
		Set<Integer> intSet;
		intSet = new TreeSet<Integer>();
		intSet.add(45);
		intSet.add(12);
		intSet.add(23);
		System.out.println(intSet.add(12));
		
		System.out.println(intSet);
		
		Set<String> stringSet;
		stringSet = new TreeSet<String>();
		stringSet.add("AB");
		stringSet.add("23");
		stringSet.add("ab");

		System.out.println(stringSet);

	
		Set<Double> doubleSet;
		doubleSet = new TreeSet<Double>();
		doubleSet.add(2.5);
		doubleSet.add(5.8);
		doubleSet.add(7.3);
		System.out.println(doubleSet);
		doubleSet.remove(5.8);
		doubleSet.remove(0.0);

		System.out.println(doubleSet);
		
		
		//Write a loop that prints all elements of the set
	}
}
