package Maps.Student;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class StudentGradeMapPart2 {

    private static final Scanner INPUT = new Scanner(System.in);

    private static boolean parseIntFromString(String line, int[] out) {
        if (line == null) {
            return false;
        }
        line = line.trim();
        if (line.length() == 0) {
            return false;
        }
        int i = 0;
        boolean negative = false;
        if (line.charAt(0) == '-') {
            negative = true;
            i = 1;
        }
        if (i >= line.length()) {
            return false;
        }
        long val = 0;
        while (i < line.length()) {
            char ch = line.charAt(i);
            if (ch < '0' || ch > '9') {
                return false;
            }
            val = val * 10 + (ch - '0');
            if (val > 2147483648L) {
                return false;
            }
            i++;
        }
        if (negative) {
            if (val > 2147483648L) {
                return false;
            }
            out[0] = (int) (0 - val);
        } else {
            if (val > Integer.MAX_VALUE) {
                return false;
            }
            out[0] = (int) val;
        }
        return true;
    }

    public static void main(String[] args) {
        Map<Student, String> studentToGradeMap = new TreeMap<>();
        Map<Integer, Student> idToStudentMap = new HashMap<>();

        boolean done = false;
        while (!done) {
            String choice = printMenuAndGetChoice();
            if (choice == null || choice.isEmpty()) {
                continue;
            }
            char c = Character.toUpperCase(choice.charAt(0));
            if (c == 'A') {
                addStudent(studentToGradeMap, idToStudentMap);
            } else if (c == 'R') {
                removeStudent(studentToGradeMap, idToStudentMap);
            } else if (c == 'M') {
                modifyStudent(studentToGradeMap, idToStudentMap);
            } else if (c == 'P') {
                printGrades(studentToGradeMap);
            } else if (c == 'Q') {
                done = true;
            }
        }
    }

    public static String printMenuAndGetChoice() {
        System.out.println();
        System.out.println("--- Student Grade Map (Part 2) ---");
        System.out.println("A - Add student");
        System.out.println("R - Remove student (by ID)");
        System.out.println("M - Modify grade (by ID)");
        System.out.println("P - Print all grades");
        System.out.println("Q - Quit");
        System.out.print("Enter choice: ");
        return INPUT.next();
    }

    public static void printGrades(Map<Student, String> studentToGradeMap) {
        System.out.println("Student Grade List");
        for (Student s : studentToGradeMap.keySet()) {
            System.out.println(s.getLastName() + ", " + s.getFirstName() + " (" + s.getId() + "): "
                    + studentToGradeMap.get(s));
        }
    }

    public static void modifyStudent(
            Map<Student, String> studentToGradeMap,
            Map<Integer, Student> idToStudentMap) {
        INPUT.nextLine();
        System.out.print("Student ID: ");
        String idLine = INPUT.nextLine();
        int[] idBuf = new int[1];
        if (!parseIntFromString(idLine, idBuf)) {
            System.out.println("Error: invalid student ID.");
            return;
        }
        int id = idBuf[0];
        Student s = idToStudentMap.get(id);
        if (s == null) {
            System.out.println("There is no student with ID " + id + ".");
            return;
        }
        String oldGrade = studentToGradeMap.get(s);
        System.out.print("New grade: ");
        String grade = INPUT.nextLine().trim();
        studentToGradeMap.put(s, grade);
        String name = s.getFirstName() + " " + s.getLastName();
        System.out.println(name + "'s grade went from " + oldGrade + " to " + grade + ".");
    }

    public static void removeStudent(
            Map<Student, String> studentToGradeMap,
            Map<Integer, Student> idToStudentMap) {
        INPUT.nextLine();
        System.out.print("Student ID to remove: ");
        String idLine = INPUT.nextLine();
        int[] idBuf = new int[1];
        if (!parseIntFromString(idLine, idBuf)) {
            System.out.println("Error: invalid student ID.");
            return;
        }
        int id = idBuf[0];
        Student s = idToStudentMap.get(id);
        if (s == null) {
            System.out.println("Can't remove — there is no student with ID " + id + ".");
            return;
        }
        System.out.print("Are you sure you want to remove this student? (yes/no): ");
        String answer = INPUT.nextLine().trim();
        boolean yes = false;
        if (answer.equalsIgnoreCase("yes")) {
            yes = true;
        }
        if (answer.equalsIgnoreCase("y")) {
            yes = true;
        }
        if (!yes) {
            System.out.println("Removal was cancelled.");
            return;
        }
        idToStudentMap.remove(id);
        studentToGradeMap.remove(s);
        System.out.println(s.getFirstName() + " " + s.getLastName() + " has been removed.");
    }

    public static void addStudent(
            Map<Student, String> studentToGradeMap,
            Map<Integer, Student> idToStudentMap) {
        INPUT.nextLine();
        System.out.print("First name: ");
        String first = INPUT.nextLine().trim();
        System.out.print("Last name: ");
        String last = INPUT.nextLine().trim();
        System.out.print("Student ID (integer): ");
        String idLine = INPUT.nextLine();
        int[] idBuf = new int[1];
        if (!parseIntFromString(idLine, idBuf)) {
            System.out.println("Error: ID must be an integer.");
            return;
        }
        int id = idBuf[0];
        if (idToStudentMap.containsKey(id)) {
            System.out.println("Error: student ID " + id + " already exists.");
            return;
        }
        Student s = new Student(first, last, id);
        System.out.print("Grade: ");
        String grade = INPUT.nextLine().trim();
        idToStudentMap.put(id, s);
        studentToGradeMap.put(s, grade);
    }
}
