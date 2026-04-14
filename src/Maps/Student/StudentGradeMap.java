package Maps.Student;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class StudentGradeMap {

    private static final Scanner INPUT = new Scanner(System.in);

    public static void main(String[] args) {
        Map<String, String> gradeMap = new TreeMap<>();

        boolean done = false;
        while (!done) {
            String choice = printMenuAndGetChoice();
            if (choice == null || choice.isEmpty()) {
                continue;
            }
            char c = Character.toUpperCase(choice.charAt(0));
            if (c == 'A') {
                addStudent(gradeMap);
            } else if (c == 'R') {
                removeStudent(gradeMap);
            } else if (c == 'M') {
                modifyStudent(gradeMap);
            } else if (c == 'P') {
                printGrades(gradeMap);
            } else if (c == 'Q') {
                done = true;
            }
        }
    }

    public static String printMenuAndGetChoice() {
        System.out.println();
        System.out.println("--- Student Grade Map ---");
        System.out.println("A - Add student");
        System.out.println("R - Remove student");
        System.out.println("M - Modify grade");
        System.out.println("P - Print all grades");
        System.out.println("Q - Quit");
        System.out.print("Enter choice: ");
        return INPUT.next();
    }

    public static void printGrades(Map<String, String> gradeMap) {
        System.out.println("Student Grade List");
        for (Map.Entry<String, String> entry : gradeMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void modifyStudent(Map<String, String> gradeMap) {
        System.out.print("Student name: ");
        INPUT.nextLine();
        String name = INPUT.nextLine().trim();
        if (!gradeMap.containsKey(name)) {
            System.out.println("Error: no student named \"" + name + "\".");
            return;
        }
        System.out.print("New grade: ");
        String grade = INPUT.nextLine().trim();
        gradeMap.put(name, grade);
    }

    public static void removeStudent(Map<String, String> gradeMap) {
        System.out.print("Student name to remove: ");
        INPUT.nextLine();
        String name = INPUT.nextLine().trim();
        String removed = gradeMap.remove(name);
        if (removed == null) {
            System.out.println("Error: no student named \"" + name + "\".");
        }
    }

    public static void addStudent(Map<String, String> gradeMap) {
        System.out.print("Student name: ");
        INPUT.nextLine();
        String name = INPUT.nextLine().trim();
        if (gradeMap.containsKey(name)) {
            System.out.println("Error: student \"" + name + "\" already exists.");
            return;
        }
        System.out.print("Grade: ");
        String grade = INPUT.nextLine().trim();
        gradeMap.put(name, grade);
    }
}
