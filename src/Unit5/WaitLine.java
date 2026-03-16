package Unit5;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class WaitLine {
	private Queue<Patient> waitLine;
	
	public WaitLine() {
		waitLine = new LinkedList<Patient>();
	}
	
	public void addPatient(String name) {
		Patient patient = new Patient(name);
		waitLine.offer(patient);
		System.out.println(name + " has been added to the wait line.");
	}
	
	public void removePatient() {
		if (waitLine.isEmpty()) {
			System.out.println("No patients in the wait line.");
			return;
		}
		Patient nextPatient = waitLine.poll();
		nextPatient.setExitTime(System.currentTimeMillis());
		System.out.println(nextPatient.getName() + " is now seeing the doctor.");
		System.out.println("Total time in office: " + (nextPatient.getTotalTime() / 1000) + " seconds");
	}
	
	public double averageWaitTime() {
		if (waitLine.isEmpty()) {
			return 0.0;
		}
		double totalWait = 0;
		int count = 0;
		Queue<Patient> temp = new LinkedList<Patient>();
		
		while (!waitLine.isEmpty()) {
			Patient p = waitLine.poll();
			totalWait += p.getWaitTime();
			count++;
			temp.offer(p);
		}
		
		while (!temp.isEmpty()) {
			waitLine.offer(temp.poll());
		}
		
		return (double) totalWait / count;
	}
	
	public void displayQueue() {
		if (waitLine.isEmpty()) {
			System.out.println("The wait line is empty.");
			return;
		}
		System.out.println("Current Wait Line:");
		Queue<Patient> temp = new LinkedList<Patient>();
		
		while (!waitLine.isEmpty()) {
			Patient p = waitLine.poll();
			System.out.println(p);
			temp.offer(p);
		}
		
		while (!temp.isEmpty()) {
			waitLine.offer(temp.poll());
		}
	}
	
	public static void main(String[] args) {
		WaitLine office = new WaitLine();
		Scanner input = new Scanner(System.in);
		int choice = 0;
		
		while (choice != 5) {
			System.out.println("\nMenu");
			System.out.println("1. Add Patient");
			System.out.println("2. Remove Patient");
			System.out.println("3. Average Wait Time");
			System.out.println("4. Display Queue");
			System.out.println("5. End");
			System.out.print("type 1,2,3,4 or 5: ");
			
			choice = input.nextInt();
			input.nextLine();
			
			if (choice == 1) {
				System.out.print("Enter patient name: ");
				String name = input.nextLine();
				office.addPatient(name);
			} else if (choice == 2) {
				office.removePatient();
			} else if (choice == 3) {
				double avg = office.averageWaitTime();
				System.out.println("Average wait time: " + avg + " seconds");
			} else if (choice == 4) {
				office.displayQueue();
			} else if (choice == 5) {
				System.out.println("Exited");
			} else {
				System.out.println("Invalid choice. Please enter 1, 2, 3, 4, or 5.");
			}
		}
		
	}
}
