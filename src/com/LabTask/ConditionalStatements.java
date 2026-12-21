package com.LabTask;

import java.util.*;

public class ConditionalStatements {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
//		
		
//    POSTIVE OR NEGITIVE -------------------------------------------------------------

//		System.out.println("Enter the value of A : ");
//		int A = sc.nextInt();
//		if (A >= 0) {
//			System.out.println("Given number is a Positive Number");
//		} else {
//			System.out.println("Given number is a Negitive Number");
//		}
		
//		CHECK THE NUM = NUMB2-------------------------------------------------------------

//		System.out.println("Enter the value of NUM-2");
//		String NUM_1 = "1234";
//		String NUM_2 =  sc.nextLine();;
//		
//		if (NUM_1.equals( NUM_2)) {
//			System.out.println("Grant Access");
//		} else {
//			System.out.println("No Access");
//		}
		
//		CHECK A NUMBER EVEN OR ODD --------------------------------------------------------------------
		
		System.out.println("Enter the value of the NUM");
		int num = sc.nextInt();
		if(num%2 == 0) {
			System.out.println("NUM is EVEN");
		}else {
			System.out.println("NUM is ODD");
		}

	}

}
