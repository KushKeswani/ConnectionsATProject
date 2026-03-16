package Sets;

import java.util.HashSet;
import java.util.Set;

public class HashSetIntro {
	public static void main(String args[]) {
		Set<Integer> intSet;

		
		//Try adding additional elements to both sets and change the order you add them
		//Try to determine how the values are ordered
		intSet = new HashSet<Integer>();
		intSet.add(23);
		intSet.add(45);
		intSet.add(12);
		System.out.println(intSet.add(12));//what's happening here?
		
		System.out.println(intSet);
	
		
		Set<String> stringSet;
		stringSet = new HashSet<String>();
		stringSet.add("23");
		stringSet.add("ab");
		stringSet.add("AB");
		System.out.println(stringSet);
		
		Set<Double> doubleSet;

		doubleSet = new HashSet<Double>();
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
