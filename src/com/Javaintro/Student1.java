package com.Javaintro;
class Student1 {

    int id;
    String name;

    Student1(int id, String name) {

        this.id = id;
        this.name = name;

        System.out.println("Normal constructor called");
    }

    Student1(Student1 s1) {

        this.id = s1.id;
        this.name = s1.name;

        System.out.println("Copy constructor called");
    }

    void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {

        System.out.println("Main started");

        Student1 s1 = new Student1(101, "Faizu");

        Student1 s2 = new Student1(s1);

        System.out.println("First object:");
        s1.display();

        System.out.println("Second object:");
        s2.display();

        System.out.println("Main ended");
    }
    
}
