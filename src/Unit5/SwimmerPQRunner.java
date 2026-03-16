package Unit5;

public class SwimmerPQRunner
{
	public static void main ( String[] args )
	{
		SwimmerPQ test = new SwimmerPQ();

		test.add(new Swimmer(1, 1, 1));
		test.add(new Swimmer(2, 2, 2));
		test.add(new Swimmer(1, 2, 3));
		test.add(new Swimmer(3, 2, 1));
		test.add(new Swimmer(2, 1, 3));
		test.add(new Swimmer(2, 3, 1));
		test.add(new Swimmer(3, 1, 2));
		test.add(new Swimmer(3, 3, 3));
		test.add(new Swimmer(3, 3, 2));

		System.out.println("--------------------------");
		System.out.println();
		System.out.println("toString() -   " + test);
		System.out.println("getMin() (not remove min) -   " + test.getMin());
		System.out.println("getNaturalOrder() -   " + test.getNaturalOrder());
		System.out.println();
		System.out.println(test);
		System.out.println("getMin() - " + test.getMin());
		System.out.println("removeMin() - " + test.removeMin());
		System.out.println();

		System.out.println(test);
		System.out.println("getMin() - " + test.getMin());
		System.out.println("removeMin() - " + test.removeMin());
		System.out.println();
		System.out.println(test);
	}
}
