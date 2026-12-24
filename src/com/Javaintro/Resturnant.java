
package com.Javaintro;

import java.util.*;

public class Resturnant {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		int bill;
		int totalBill = 0;
		int choice;
		System.out.println();
		System.out.println("------------WELCOME TO MY RESTURANT--------------");

		do {

			System.out.println("Enter the Dish");
			System.out.println("1. Veg");
			System.out.println("2. NON-Veg");
			System.out.println("3. Drinks");

			int dish = sc.nextInt();

			switch (dish) {
			case 3 -> {
				System.out.println("Drinks Menu");
				System.out.println("---------------------------------");
				System.out.println(" 1.Coco cola price is 19");
				System.out.println(" 2.Pepsi price is 19");
				System.out.println(" 3.Maza price is 25");
				System.out.println(" 4.ThumsUp price is 20");
				System.out.println(" 5.Spirit price is 20");
				System.out.println("----------------------------------");
				System.out.println("Enter the Drinks Code ");
				int item = sc.nextInt();
				switch (item) {
				case 1 -> {
					bill = 19;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}
				case 2 -> {
					bill = 19;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}
				case 3 -> {
					bill = 25;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}
				case 4 -> {
					bill = 20;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}
				case 5 -> {
					bill = 20;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}
				default -> System.out.println("Item is not available");

				}
			}

			case 1 -> {

				System.out.println("VEG MENU");
				System.out.println("-------------------------------------");
				System.out.println("1. Mushroom Biryani price is 150");
				System.out.println("2. Veg Biryani price is 120");
				System.out.println("3. Veg Rice price is 160");
				System.out.println("4. Panner Biryani price is 200");
				System.out.println("-------------------------------------");

				System.out.println("Enter the veg Item code");

				int Item = sc.nextInt();

				switch (Item) {

				case 1 -> {
					bill = 150;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}

				case 2 -> {
					bill = 120;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}

				case 3 -> {
					bill = 160;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}

				case 4 -> {
					bill = 200;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}

				default -> System.out.println("Item is not available");
				}
			}

			case 2 -> {

				System.out.println("NON-VEG MENU");
				System.out.println("-------------------------------------");
				System.out.println("1. Chicken Biryani price is 250");
				System.out.println("2. Chicken Fried Rice price is 180");
				System.out.println("3. Mutton Biryani price is 300");
				System.out.println("4. Fish Biryani price is 220");
				System.out.println("-------------------------------------");

				System.out.println("Enter the Non-Veg Item code");

				int Item = sc.nextInt();

				switch (Item) {

				case 1 -> {
					bill = 250;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}

				case 2 -> {
					bill = 180;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}

				case 3 -> {
					bill = 300;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}

				case 4 -> {
					bill = 220;
					totalBill = totalBill + bill;
					System.out.println("BILL of this Item : " + bill);
				}

				default -> System.out.println("Item is not available");
				}
			}

			default -> System.out.println("Invalid menu choice");
			}

			System.out.println("Do you want to continue?");
			System.out.println("1 == Yes and 0 == No");

			choice = sc.nextInt();

		} while (choice == 1);

		System.out.println("-------------------------------------");
		System.out.println("Total Bill : " + totalBill);
		System.out.println("Thank you! Visit Again.");

	}
}
