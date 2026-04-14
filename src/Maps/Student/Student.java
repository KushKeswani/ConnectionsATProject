package Maps.Student;

import java.util.Objects;

public class Student implements Comparable<Student> {

    private final String firstName;
    private final String lastName;
    private final int id;

    public Student(String firstName, String lastName, int id) {
        String fn;
        if (firstName != null) {
            fn = firstName.trim();
        } else {
            fn = "";
        }
        String ln;
        if (lastName != null) {
            ln = lastName.trim();
        } else {
            ln = "";
        }
        this.firstName = fn;
        this.lastName = ln;
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getId() {
        return id;
    }

    @Override
    public int compareTo(Student other) {
        int c = lastName.compareToIgnoreCase(other.lastName);
        if (c != 0) {
            return c;
        }
        c = firstName.compareToIgnoreCase(other.firstName);
        if (c != 0) {
            return c;
        }
        return Integer.compare(id, other.id);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (getClass() != o.getClass()) {
            return false;
        }
        Student student = (Student) o;
        if (id == student.id) {
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return lastName + ", " + firstName + " (" + id + ")";
    }
}
