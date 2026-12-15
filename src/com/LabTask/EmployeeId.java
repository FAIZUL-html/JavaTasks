
package com.LabTask;

public class EmployeeId {

    // Static variable shared by all EmployeeId objects
    static int employeeIdCounter = 1001;

    // Instance block executes whenever an object is created
    {
        employeeIdCounter++;
    }

    // Instance variables
    int employeeId;
    String employeeName;
    double employeeSalary;

    // Parameterized constructor to initialize employee details
    EmployeeId(int employeeId, String employeeName, double employeeSalary) {
    	System.out.println("Two Arg Constructor Called ::");
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeSalary = employeeSalary;
    }

    // Copy constructor to copy details from an existing employee object
    EmployeeId(EmployeeId existingEmployee) {
    	System.out.println("Copy Constructor Called ::");

        this.employeeId = existingEmployee.employeeId;
        this.employeeName = existingEmployee.employeeName;
        this.employeeSalary = existingEmployee.employeeSalary;
    }

    // Main method: Execution starts here
    public static void main(String[] args) {

        // Creating the first employee object
        EmployeeId employee1 =
                new EmployeeId(employeeIdCounter, "Rahul", 45000.00);

        // Displaying first employee details
        employee1.displayEmployeeDetails();

        // Creating the second employee object using copy constructor
        EmployeeId employee2 = new EmployeeId(employee1);

        // Displaying copied employee details
        employee2.displayEmployeeDetails();
    }

    // Method to display employee information using concatenation
    void displayEmployeeDetails() {

        System.out.println("Employee ID     : " + employeeId);
        System.out.println("Employee Name   : " + employeeName);
        System.out.println("Employee Salary : " + employeeSalary);

        System.out.println("--------------------------------");
    }
}
