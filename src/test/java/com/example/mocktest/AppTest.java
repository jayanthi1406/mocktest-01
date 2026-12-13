
package com.example.mocktest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppTest {

    private StudentManagementSystem system;

    @BeforeEach
    public void setUp() {
        system = new StudentManagementSystem();
    }

    @Test
    public void testAddStudent() {
        System.out.println("Testing add student");

        Student student = new Student(101, "Jayanthi", "AIML");
        system.addStudent(student);

        assertNotNull(system.getStudent(101));
        assertEquals("Jayanthi", system.getStudent(101).getName());
    }

    @Test
    public void testGetStudent() {
        system.addStudent(new Student(101, "Jayanthi", "AIML"));

        Student student = system.getStudent(101);

        assertNotNull(student);
        assertEquals(101, student.getId());
        assertEquals("Jayanthi", student.getName());
        assertEquals("AIML", student.getDepartment());
    }

    @Test
    public void testGetNonExistingStudent() {
        assertNull(system.getStudent(999));
    }

    @Test
    public void testUpdateStudent() {
        system.addStudent(new Student(101, "Jayanthi", "AIML"));

        system.updateStudent(101, "Jayanthi Kumar", "CSE");

        Student student = system.getStudent(101);

        assertEquals("Jayanthi Kumar", student.getName());
        assertEquals("CSE", student.getDepartment());
    }

    @Test
    public void testDeleteStudent() {
        system.addStudent(new Student(101, "Jayanthi", "AIML"));

        system.deleteStudent(101);

        assertNull(system.getStudent(101));
    }

    @Test
    public void testInvalidStudentId() {
        Student student = new Student(-1, "Rahul", "CSE");

        assertThrows(IllegalArgumentException.class,
                () -> system.addStudent(student));
    }

    @Test
    public void testEmptyStudentName() {
        Student student = new Student(102, "", "CSE");

        assertThrows(IllegalArgumentException.class,
                () -> system.addStudent(student));
    }

    @Test
    public void testEmptyDepartment() {
        Student student = new Student(103, "Rahul", "");

        assertThrows(IllegalArgumentException.class,
                () -> system.addStudent(student));
    }

    @Test
    public void testDuplicateStudentId() {
        system.addStudent(new Student(101, "Jayanthi", "AIML"));

        assertThrows(IllegalArgumentException.class,
                () -> system.addStudent(
                        new Student(101, "Rahul", "CSE")));
    }

    @Test
    public void testUpdateNonExistingStudent() {
        assertThrows(IllegalArgumentException.class,
                () -> system.updateStudent(999, "Rahul", "CSE"));
    }

    @Test
    public void testDeleteNonExistingStudent() {
        assertThrows(IllegalArgumentException.class,
                () -> system.deleteStudent(999));
    }

    @Test
    public void testGetAllStudents() {
        system.addStudent(new Student(101, "Jayanthi", "AIML"));
        system.addStudent(new Student(102, "Rahul", "CSE"));

        assertEquals(2, system.getAllStudents().size());
    }

    @Test
    public void testEmptyTestMethod() {
        // Intentionally left empty
    }

    @Test
    public void testUnusedVariable() {
        int unusedValue = 100;
        assertTrue(true);
    }
}
