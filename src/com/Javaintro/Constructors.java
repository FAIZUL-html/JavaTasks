package com.Javaintro;

class Student {

    int id;
    String name;
    int age;
    double marks;

    // Constructor 1: No arguments
    Student() {
        this(101, "Faisal");
        System.out.println("Default constructor executed");
    }

    // Constructor 2: Two arguments
    Student(int id, String name) {
        this(id, name, 21);
        System.out.println("Two-parameter constructor executed");
    }

    // Constructor 3: Three arguments
    Student(int id, String name, int age) {
        this(id, name, age, 85.5);
        System.out.println("Three-parameter constructor executed");
    }

    // Constructor 4: Four arguments
    Student(int id, String name, int age, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;

        System.out.println("Four-parameter constructor executed");
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
        System.out.println("Student Marks: " + marks);
    }

    public static void main(String[] args) {

        Student s = new Student();

        System.out.println();

        s.display();
    }
}

