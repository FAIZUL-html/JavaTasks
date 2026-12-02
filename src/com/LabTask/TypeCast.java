package com.LabTask;

public class TypeCast {
	 static TypeCast t = new TypeCast()
	byte itemcount ;
	static double price ;
	static int discount ; 
	char grade ;
	static float extra_Discount;
	double finalbill ;
	public static void main(String[] args) {
		;
		t.itemcount = 4;
		t. price = 333;
		t.discount = (int) 19.678;
		
		t. extra_Discount =(float) ( discount + 19.878);
		
		t. finalbill = (int) (( price *discount)/100)*extra_Discount/100;
		// TODO Auto-generated method stub
		t.grade= 88;
		System.out.println(t.finalbill );
		System.out.println(t.price );
		
		System.out.println(t.grade );

	}

}
