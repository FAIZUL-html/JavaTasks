
package com.LabTask;

import java.util.Scanner;

/**
 * Program to calculate the average marks of three subjects.
 *
 * @author Faisal
 */
public class Operator_day2 {

    // Scanner object to read user input
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Get marks from the user
        System.out.print("Enter Maths marks: ");
        int maths = sc.nextInt();

        System.out.print("Enter Hindi marks: ");
        int hindi = sc.nextInt();

        System.out.print("Enter English marks: ");
        int english = sc.nextInt();

        // Calculate and display the average
        calculateAverage(maths, hindi, english);
    }

    /**
     * Calculates the average marks of the subjects.
     *
     * @param maths   Marks obtained in Maths
     * @param hindi   Marks obtained in Hindi
     * @param english Marks obtained in English
     */
    static void calculateAverage(int maths, int hindi, int english) {

        // Calculate the sum of all subject marks
        int totalMarks = maths + hindi + english;

        // Get the total number of subjects
        System.out.print("Enter total number of subjects: ");
        int totalSubjects = sc.nextInt();

        // Calculate average marks
        double average = (double) totalMarks / totalSubjects;

        // Display the result
        System.out.println("Average marks = " + average);
    }
}
