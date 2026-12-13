
package com.example.mocktest;

import java.util.ArrayList;
import java.util.List;

class Student {

    private int id;
    private String name;
    private String department;

    public Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Student ID: " + id
                + ", Name: " + name
                + ", Department: " + department;
    }
}

class StudentManagementSystem {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (student == null || student.getId() <= 0
                || student.getName() == null || student.getName().isBlank()
                || student.getDepartment() == null || student.getDepartment().isBlank()) {
            throw new IllegalArgumentException("Invalid student details");
        }

        if (getStudent(student.getId()) != null) {
            throw new IllegalArgumentException("Student already exists");
        }

        students.add(student);
    }

    public Student getStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public void updateStudent(int id, String name, String department) {
        Student student = getStudent(id);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        if (name == null || name.isBlank()
                || department == null || department.isBlank()) {
            throw new IllegalArgumentException("Invalid student details");
        }

        student.setName(name);
        student.setDepartment(department);
    }

    public void deleteStudent(int id) {
        Student student = getStudent(id);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        students.remove(student);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
}

public class App {

    public static void main(String[] args) {

        StudentManagementSystem system = new StudentManagementSystem();

        system.addStudent(new Student(101, "Jayanthi", "AIML"));
        system.addStudent(new Student(102, "Rahul", "CSE"));

        System.out.println("Student Management System");

        System.out.println("\nRetrieved Student:");
        System.out.println(system.getStudent(101));

        system.updateStudent(102, "Rahul Kumar", "ISE");

        system.deleteStudent(101);

        System.out.println("\nRemaining Students:");
        system.getAllStudents().forEach(System.out::println);
    }
}
