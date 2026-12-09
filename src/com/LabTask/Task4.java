package com.LabTask;

public class Task4 {
	String name;
	double sal;
	String Com;

	Task4(String name, double sal, String Com) {
		this.name = name;
		this.sal = sal;
		this.Com = Com;

	}

	Task4(String name, double sal) {
		this.name = name;
		this.sal = sal;

	}

	Task4() {

		this("faizu", 3000000.0);
	}

	public static void main(String[] args) {
		Task4 t1 = new Task4("Faizu", 300000.0, "Wipro");
		t1.display();
		Task4 t2 = new Task4("King", 200000.0);
		t2.display();
		Task4 t3 = new Task4("Black", 100000.0, "Delolite");
		t3.display();
		Task4 t4 = new Task4();
		t4.display();

		// TODO Auto-generated method stub

	}

	void display() {
		System.out.println("Name of the Employee :" + name);
		System.out.println("Salary of the Employee :" + sal);
		System.out.println("Company of the Employee :" + Com);
		System.out.println("****************************************");

	}

}
