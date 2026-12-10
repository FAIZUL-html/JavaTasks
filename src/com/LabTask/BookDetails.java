package com.LabTask;

public class BookDetails {
	String Title;
	static double Price;
	static int cost;

	BookDetails() {

		System.out.println("No Arg called");
		Title = "Ideas never dies";
		Price = 3333.45;

	}

	BookDetails(String Title, double Price) {
		System.out.println();
		System.out.println("One Arg called");
		this.Title = Title;
		this.Price = Price;

	}

	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println();
		BookDetails B1 = new BookDetails();
		B1.display();
		cost = (int) Price;

		BookDetails B2 = new BookDetails("Destiny", 7777.444);
		B2.display();

		cost = (int) Price + cost;
		total_Cost();
		System.out.println();
		System.out.println("Main method Ended");

	}

	void display() {
		System.out.println("Title of the book = " + Title);

		System.out.println("Price of the book = " + Price + " " + "RS");

	}

	static void total_Cost() {
		System.out.println();
		System.out.println("Total Costs of the book = " + cost + " " + "RS");

	}

}
