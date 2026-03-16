package DONOW;

public class endingProgram {
	

	public static int countOddDigits(int num)	{
		if(num<10)
		if((num%10 ) %2!=0)
		return 1;
		else
		return 0;
		if ((num%10 ) %2!=0)
		return 1 + countOddDigits(num/10);
		else
		return countOddDigits(num/10);
		
		

	}
	
	
	
	public static void main(String[] args) {

		
		// Testers for countOddDigits
		System.out.println("# of odds in 4532: " + countOddDigits(4532));
		System.out.println("# of odds in 1114532: " + countOddDigits(1114532));
		System.out.println("# of odds in 2245327: " + countOddDigits(2245327));
		System.out.println("# of odds in 13579: " + countOddDigits(13579));

	}

}

//  Expected Outcome
//	# of odds in 4532: 2
//	# of odds in 1114532: 5
//	# of odds in 2245327: 3
//	# of odds in 13579: 5
