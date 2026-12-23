
package com.ConditionalStaements;

import java.util.*;

public class SwitchStatements {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("Enter the jersey number");
            int jno = sc.nextInt();

            switch (jno) {

                case 45 -> {
                    System.out.println("Hitman");
                    System.out.println("GOAT");
                }

                case 18 -> {
                    System.out.println("Kohli");
                    System.out.println("KING");
                }

                case 7 -> {
                    System.out.println("Mahi");
                    System.out.println("WicketKeeper");
                }

                case 77 -> {
                    System.out.println("RABADA");
                    System.out.println("BEST BOWLER");
                }

                case 8 -> {
                    System.out.println("MILLER");
                    System.out.println("GOATEST CAPTAIN");
                }

                default -> System.out.println("Invalid Jersey Number");
            }

            System.out.println("Do you want to continue? (1 = Yes / 0 = No)");
            choice = sc.nextInt();

        } while (choice == 1);

        System.out.println("Program Ended");

    }
}
