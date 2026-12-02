package com.LabTask;



public class Employee {

    int empId;
    String empName;
    long mobileNumber;
    String departmentName;
    double baseSalary;
    double totalSalary;
    int age;
    boolean active;
    String gender;
    double bonus;

    static int id = 100;

    // Set employee details
    void setDetails(String name, long mobile, String dept,
                    double salary, int empAge, boolean empActive,
                    String empGender, double empBonus) {

        empId = ++id;
        empName = name;
        mobileNumber = mobile;
        departmentName = dept;
        baseSalary = salary;
        age = empAge;
        active = empActive;
        gender = empGender;
        bonus = empBonus;
    }

    // Calculate total salary
    void calculateSalary() {
        totalSalary = baseSalary + bonus;
    }

    // Display employee details
    void display() {

        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Department Name: " + departmentName);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Total Salary: " + totalSalary);
        System.out.println("Age: " + age);
        System.out.println("Active: " + active);
        System.out.println("Gender: " + gender);
        System.out.println("Bonus: " + bonus);

        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.setDetails("Rahul", 9876543210L, "IT",
                25000, 23, true, "Male", 5000);

        e2.setDetails("Priya", 9876543211L, "HR",
                30000, 24, true, "Female", 4000);

        e3.setDetails("Arun", 9876543212L, "Testing",
                20000, 22, false, "Male", 3000);

        e1.calculateSalary();
        e2.calculateSalary();
        e3.calculateSalary();

        e1.display();
        e2.display();
        e3.display();
    }
}
