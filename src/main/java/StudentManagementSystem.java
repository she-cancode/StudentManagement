import interfaces.Person;
import models.Student;
import models.Box;
import utils.FileHandler;


import java.util.*;

public class StudentManagementSystem implements Person {
    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("Welcome to the Student Management System");

        Student s1 = new Student("Alice", 1, Arrays.asList(90, 80));
        FileHandler.saveStudent(s1);

        List<Student> studentList = FileHandler.loadStudents();

        for (Student s : studentList) {
            s.displayInfo();
            s.calculateGrade();
        }

        Box<String> messageBox = new Box<>();
        messageBox.set("System running with Generics support.");
        System.out.println(messageBox.get());

        System.out.println("Factorial of 5: " + factorial(5));
    }

    @Override
    public void displayInfo(){
    }
}

