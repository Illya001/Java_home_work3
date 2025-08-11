package java_hw_7_2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        Student.addStudent(students, new Student(1, "John", 20, 3.5));
        Student.addStudent(students, new Student(2, "Alice", 21, 3.8));
        Student.addStudent(students, new Student(3, "Bob", 19, 3.2));
        Student.addStudent(students, new Student(4, "Diana", 22, 3.9));
        Student.addStudent(students, new Student(5, "Mike", 20, 2.9));

        System.out.println("All students:");
        Student.printAllStudents(students);

        System.out.println("\nSearching for 'Alice':");
        Student found = Student.findStudentByName(students, "Alice");
        if (found != null) {
            System.out.println("Found: " + found);
        }

        System.out.println("\nRemoving student with ID 3...");
        Student.removeStudentById(students, 3);

        System.out.println("Students after removal:");
        Student.printAllStudents(students);
    }
}
