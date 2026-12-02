package com.Methods;

class Student1 {

    void sing() {

        System.out.println("Student is singing");
        Student1 s1 = new Student1();

        s1.dance();


    }

    void dance() {

        System.out.println("Student is dancing");
        Student1 s1 = new Student1();

        s1.playCricket();


    }

    void playCricket() {

        System.out.println("Student is playing cricket");
        Student1 s1 = new Student1();

        s1.sleep();


    }

    void sleep() {

        System.out.println("Student is sleeping");
        

    }

}

public class Instance {

    public static void main(String[] args) {

        Student1 s1 = new Student1();

        s1.sing();

       

    }

}
