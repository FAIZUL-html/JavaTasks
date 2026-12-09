package com.Methods;

//import java.util.Scanner;
//
//public class MethodCalling {
//
//    static Scanner sc = new Scanner(System.in);
//
//    public static void add(int a, int b) {
//        int sum = a + b;
//
//        System.out.println("Sum: " + sum);
//        System.out.println("Enter the value of c:");
//
//        int c = sc.nextInt();
//
//        sub(sum, c);
//    }
//
//    public static void sub(int sum, int c) {
//        int difference = sum - c;
//
//        System.out.println("Subtraction: " + difference);
//        System.out.println("Enter the value of d:");
//
//        int d = sc.nextInt();
//
//        mul(difference, d);
//    }
//
//    public static void mul(int difference, int d) {
//        int product = difference * d;
//
//        System.out.println("Multiplication: " + product);
//        System.out.println("Enter the value of f:");
//
//        int f = sc.nextInt();
//
//        div(product, f);
//    }
//
//    public static void div(int product, int f) {
//        if (f == 0) {
//            System.out.println("Error: Cannot divide by zero.");
//            return;
//        }
//
//        int quotient = product / f;
//
//        System.out.println("Division: " + quotient);
//    }
//
//    public static void main(String[] args) {
//        System.out.println("Enter the values of a and b:");
//
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//
//        add(a, b);
//
//        sc.close();
//    }
//}

//public class MethodCalling {
//	int id;
//	String name;
//	double sal;
//	int age;
//
//	MethodCalling() {
//		System.out.println("N0 ARG constructor called");
//
//	}
//
//	MethodCalling(int id, String name, int age, double sal) {
//		System.out.println("ARG constructor called");
//		this.id = id;
//		this.name = name;
//		this.age = age;
//		this.sal = sal;
//
//	}
//
//	MethodCalling(int id, String name, int age) {
//		System.out.println("ARG constructor called");
//		this.id = id;
//		this.name = name;
//		this.age = age;
//		this.sal = sal;
//
//	}
//
//	public static void main(String[] args) {
//		System.out.println("Main method called");
//		MethodCalling m1 = new MethodCalling();
//		m1.id = 1;
//		m1.name = "Faizu";
//		m1.age = 22;
//		m1.sal = 1000000;
//		m1.Profile();
//
//		MethodCalling m2 = new MethodCalling(1, "black", 20, 10000);
//		m2.Profile();
//
//		MethodCalling m3 = new MethodCalling(1, "black", 20);
//		m3.Profile();
//		System.out.println(m3.Sal());
//		System.out.println("Main method Ended");
//
//	}
//
//	void Profile() {
//		System.out.println("ID :" + id);
//		System.out.println("Name :" + name);
//		System.out.println("Salary = " + sal);
//		System.out.println("Age :" + age);
//
//	}
//
//	String Sal() {
//		String NOTE = "Please Note that the Salary is based on the your Performance";
//		return NOTE;
//
//	}

//}

//class MethodCalling {
//	String Brand;
//	String Model;
//	int Price;
//
//	MethodCalling() {
//		System.out.println("NO ARG constructor called");
//
//	}
//
//	MethodCalling(String Brand, String Model) {
//		System.out.println("1st ARG constructor called");
//		this.Brand = Brand;
//		this.Model = Model;
//
//	}
//
//	MethodCalling(String Brand, String Model, int Price) {
//		System.out.println("2nd ARG constructor called");
//		this.Brand = Brand;
//		this.Model = Model;
//		this.Price = Price;
//
//	}
//
//	public static void main(String[] args) {
//		MethodCalling s1 = new MethodCalling();
//		s1.Brand = "oppo";
//		s1.Price = 11111;
//		s1.Model = "a77s";
//		s1.display();
//		MethodCalling s2 = new MethodCalling("oppo", "a77s");
//		s2.display();
//		MethodCalling s3 = new MethodCalling("oppo", "a77s", 333333);
//		s3.display();
//
//	}
//
//	void display() {
//		System.out.println("BRAND =" + Brand);
//		System.out.println("PRICE = " + Price);
//		System.out.println("MODEL = " + Model);
//
//	}
//}

import java.util.Scanner;

public class BankAccount {

	int accountNumber;
	String accountHolder;
	double balance;

	BankAccount(int accountNumber, String accountHolder, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

	void deposit(double amount) {
		balance = balance + amount;
		System.out.println("Deposit: " + amount);
	}

	void withdraw(double amount) {
		balance = balance - amount;
		System.out.println("Withdraw: " + amount);
	}

	void displayBalance() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder: " + accountHolder);
		System.out.println("Balance: " + balance);
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		BankAccount b1 = new BankAccount(101, "Faizu", 5000);

		b1.displayBalance();

		System.out.println("Enter deposit amount:");
		double amount = sc.nextDouble();
		b1.deposit(amount);

		System.out.println("Enter withdraw amount:");
		amount = sc.nextDouble();
		b1.withdraw(amount);

		b1.displayBalance();

		sc.close();
	}
}