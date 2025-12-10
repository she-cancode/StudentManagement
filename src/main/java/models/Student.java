package models;

import abstractClasses.StudentBase;
import java.util.List;

public class Student extends StudentBase {
    private final List<Integer> scores;

    public Student(String name, int id, List<Integer> scores) {
        super(name, id);
        this.scores = scores;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + getId() + ", Name: " + getName());
    }

    @Override
    public void calculateGrade() {
        int avg = scores.stream().mapToInt(Integer::intValue).sum() / scores.size();
        System.out.println("Average Score: " + avg + " -> Grade: " + getGrade(avg));
    }

    private String getGrade(int avg) {
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else return "F";
    }
}
