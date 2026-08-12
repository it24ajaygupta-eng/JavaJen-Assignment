package com.example;

public class App {
    public static void main(String[] args) {
        Student student = new Student(101, "Ajay", 82.5);

        System.out.println("Student Management Demo");
        System.out.println("-----------------------");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Marks: " + student.getMarks());
        System.out.println("Result: " + student.getResult());
    }
}
