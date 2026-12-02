package com.LabTask;
import java.util.*;

//public class TaskAdd {
//
//	public static void main (String [] args){
//	    Scanner sc = new Scanner(System.in);
//	    System.out.println("enter the value of A:");
//	    int A = sc.nextInt();
//	    System.out.println("enter the value of B:");
//	     int B = sc.nextInt();
//	     Add( A,  B);
//	     SUB( A, B);
//
//	}
//	static void Add(int A, int B){
//	    int sum = A+B;
//	    System.out.println("sum = " +sum);
//	}
//	static void SUB(int A, int B){
//	    int sub = A-B;
//	    System.out.println("sub = " +sub);
//	}
//}

public class TaskAdd {

    int a = 20;
    int b = 10;

    int addition() {
        return a + b;
    }

    int subtraction() {
        return a - b;
    }

    int multiplication() {
        return a * b;
    }

    int division() {
        return a / b;
    }

    public static void main(String[] args) {

       TaskAdd c = new TaskAdd();

        System.out.println("Addition: " + c.addition());

        System.out.println("Subtraction: " + c.subtraction());

        System.out.println("Multiplication: " + c.multiplication());

        System.out.println("Division: " + c.division());
    }
}

