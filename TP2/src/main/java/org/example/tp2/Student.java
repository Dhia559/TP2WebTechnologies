
package org.example.tp2;

public class Student {

    private int id;
    private String name;
    private String section;
    private double grade;

    public Student(int id, String name, String section, double grade) {
        this.id = id;
        this.name = name;
        this.section = section;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSection() {
        return section;
    }

    public double getGrade() {
        return grade;
    }
}
