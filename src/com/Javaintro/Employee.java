package com.Javaintro;
public class Employee {
	int empId;
	String empName;

	Employee(int empId, String empName) {
		System.out.println("Two Arg Constructor Called");

		this.empId = empId;
		this.empName = empName;

	}

	Employee(Employee E) {
		System.out.println("Copy Constructor Called");

		this.empId = E.empId;
		this.empName = E.empName;

	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println("---------------------------");
		Employee E = new Employee(77, "Faizu");

		E.display();
		Employee e2 = new Employee(E);

		e2.display();

		System.out.println("Main method ended");

	}

	void display() {
		System.out.println("ID of the Employee : " + empId);
		System.out.println("Name of the Employee : " + empName);
		System.out.println("---------------------------");

	}

}
