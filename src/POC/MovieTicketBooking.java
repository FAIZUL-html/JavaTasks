
package POC;

import java.util.*;

public class MovieTicketBooking {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		System.out.println("Enter the age of the Person");
		int age = sc.nextInt();

		String M1 = "Pushpa2";
		String M2 = "Devara";
		String M3 = "Kalki 2898 AD";
		String M4 = "Salaar";
		String P1 = "MOVIE10";
		String P2 = "FIRST20";
		String P3 = "SAVE50";

		if (age < 0) {
			System.out.println("Invalid Age");
			return;
		} else if (age < 5) {
			System.out.println("Free Entry for the Kids");
		} else if (age >= 5 && age <= 17) {
			System.out.println("He/she Got the Child ticket");
		} else {
			System.out.println("He/She got the Adult Ticket");
		}

		System.out.println("Enter the Movie Code");
		int MovieChoice = sc.nextInt();

		if (MovieChoice == 1) {
			System.out.println("You selected " + M1);
		} else if (MovieChoice == 2) {
			System.out.println("You selected " + M2);
		} else if (MovieChoice == 3) {
			System.out.println("You selected " + M3);
		} else if (MovieChoice == 4) {
			System.out.println("You selected " + M4);
		} else {
			System.out.println("Invalid code");
			return;
		}

		System.out.println("Select show Timing");
		int show = sc.nextInt();

		int ticketPrice = 0;

		if (show >= 730 && show <= 1230) {
			System.out.println("Morning Show");
			ticketPrice = 150;
		} else if (show >= 1330 && show <= 1630) {
			System.out.println("Afternoon Show");
			ticketPrice = 180;
		} else if (show >= 1730 && show <= 2030) {
			System.out.println("Evening Show");
			ticketPrice = 220;
		} else if (show >= 2130 && show <= 2359) {
			System.out.println("Night Show");
			ticketPrice = 250;
		} else {
			System.out.println("Invalid Show Timing");
			return;
		}

		System.out.println("How many tickets you want for this show");
		int count = sc.nextInt();

		if (count <= 0) {
			System.out.println("Invalid Ticket Count");
			return;
		}

		int finalPrice = ticketPrice;

		if (age < 5) {
			finalPrice = 0;
		} else if (age >= 5 && age <= 17) {
			finalPrice = ticketPrice - (ticketPrice * 20 / 100);
		}
		

		int totalPrice = count * finalPrice;

System.out.println("Do you have a Promo Code? (yes/no)");

String choice = sc.next();

int discount = 0;

if (choice.equalsIgnoreCase("yes")) {

    System.out.println("Enter Promo Code");
    String promoCode = sc.next();

    if (promoCode.equalsIgnoreCase(P1)) {
        discount = totalPrice * 10 / 100;
    } 
    else if (promoCode.equalsIgnoreCase(P2)) {
        discount = totalPrice * 20 / 100;
    } 
    else if (promoCode.equalsIgnoreCase(P3)) {
        discount = 50;
    } 
    else {
        System.out.println("Invalid Promo Code");
    }

} 
else if (!choice.equalsIgnoreCase("no")) {
    System.out.println("Invalid Choice");
}

int finalAmount = totalPrice - discount;

System.out.println("One Ticket Base Price: " + ticketPrice);
System.out.println("One Ticket Final Price: " + finalPrice);
System.out.println("Number of Tickets: " + count);
System.out.println("Total Ticket Price: " + totalPrice);
System.out.println("Promo Discount: " + discount);
System.out.println("Final Amount: " + finalAmount);

	}
}
