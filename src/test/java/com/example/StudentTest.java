package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentTest {
    @Test
    void testStudentDetails() {
        Student student = new Student(101, "Saurabh", 82.5);
        assertEquals(101, student.getId());
        assertEquals("Saurabh", student.getName());
        assertEquals(82.5, student.getMarks());
    }

    @Test
    void testPassResult() {
        Student student = new Student(101, "Saurabh", 82.5);
        assertEquals("PASS", student.getResult());
    }

    @Test
    void testFailResult() {
        Student student = new Student(102, "Rahul", 35);
        assertEquals("FAIL", student.getResult());
    }
}
