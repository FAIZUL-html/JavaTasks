
package com.Javaintro;

class University {

    String universityName;

    University() {
        this("JNTU Kakinada");
        System.out.println("University default constructor");
    }

    University(String universityName) {
        this.universityName = universityName;
        System.out.println("University parameterized constructor");
        System.out.println("University Name: " + universityName);
    }
}

class College extends University {

    String collegeName;
    String location;

    College() {
        this("Sheshadri Rao Gudlavalleru Engineering College",
             "Gudlavalleru");
        System.out.println("College default constructor");
    }

    College(String collegeName, String location) {
        super("JNTU Kakinada");

        this.collegeName = collegeName;
        this.location = location;

        System.out.println("College parameterized constructor");
        System.out.println("College Name: " + collegeName);
        System.out.println("Location: " + location);
    }
}

public class ConstructorChaining extends College {

    int studentId;
    String studentName;
    double cgpa;

    ConstructorChaining() {
        this(101);
        System.out.println("Student default constructor");
    }

    ConstructorChaining(int studentId) {
        this(studentId, "Faizu");
        System.out.println("Student ID constructor");
    }

    ConstructorChaining(int studentId, String studentName) {
        super();

        this.studentId = studentId;
        this.studentName = studentName;
        this.cgpa = 7.6;

        System.out.println("Student parameterized constructor");
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("CGPA: " + cgpa);
    }

    void displayDetails() {

        System.out.println("\n----- Student Details -----");

        System.out.println("University: " + universityName);
        System.out.println("College: " + collegeName);
        System.out.println("Location: " + location);
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("CGPA: " + cgpa);
    }

    public static void main(String[] args) {

        System.out.println("Main method started");

        ConstructorChaining student =
                new ConstructorChaining();

        student.displayDetails();

        System.out.println("\nMain method ended");
    }
}
