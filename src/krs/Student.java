package krs;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String nim;
    private String name;
    private List<Course> courses;
    private final int MAX_SKS = 24;

    public Student(String nim, String name) {
        this.nim = nim;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getNim() { return nim; }
    public String getName() { return name; }

    public int totalSks() {
        int sum = 0;
        for (Course c : courses) sum += c.getSks();
        return sum;
    }

    public boolean canAddCourse(Course c) {
        return totalSks() + c.getSks() <= MAX_SKS;
    }

    public boolean addCourse(Course c) {
        if (canAddCourse(c)) {
            courses.add(c);
            return true;
        }
        return false;
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }
}