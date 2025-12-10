package utils;
import models.Student;
import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String FILE_PATH = "students.txt";

    public static void saveStudent(Student student) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            bw.write(student.getId() + "," + student.getName() + ",90,80");
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error writing student data: " + e.getMessage());
        }
    }

    public static List<Student> loadStudents() {
        List<Student> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                List<Integer> scores = Arrays.asList(Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
                list.add(new Student(name, id, scores));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading student data: " + e.getMessage());
        }
        return list;
    }
}
