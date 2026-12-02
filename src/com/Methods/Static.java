package com.Methods;

import com.Methods.Student;

class Student {
	

  static void read() {

        System.out.println("Student is reading");

    }

    static void write() {

        System.out.println("Student is writing");

    }

    static void listen() {

        System.out.println("Student is listening");
       


    }

}

public class Static {
	static Student s =new Student();
	
    public static void main(String[] args) {

        s.read();
    	

        Student.write();

        Student.listen();

    }

}
