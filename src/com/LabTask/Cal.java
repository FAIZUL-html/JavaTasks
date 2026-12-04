package com.LabTask;

public class Cal {

	public static void main(String[] args) {
		int Mobile = 15000;
		long bank_balance = 50000000L;
		float GST = 18.5F;
		double Discount = 12.5 / 100;
		double Finalbalance = 0;
		System.out.println(Calculate(Mobile, bank_balance, GST, Discount, Finalbalance));
		System.out.println(Mobile);
		System.out.println(GST);
		System.out.println(bank_balance);
		System.out.println(Discount);

	}

	static double Calculate(int Mobile, long bank_balance, float GST, double Discount, double Finalbalace) {
		double Price = Mobile - Mobile * Discount;
		double FinalPrice = Price + (Price * GST / 100);
		double Finalbalance = bank_balance - FinalPrice;
		System.out.println(Finalbalance);

		return FinalPrice;

	}
}
