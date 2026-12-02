package com.Javaintro;

class Cricket {
	

    // Static Variables
    static String countryName = "India";
    static String countryCode = "IND";

    // Instance Variables
    int jerseyNumber;
    String cricketerName;
    
  

    void display() {
    	  Cricket c1 = new Cricket();

    	    c1.jerseyNumber = 18;
    	    c1.cricketerName = "Virat Kohli";
    	    c1.display();


        System.out.println("Country Name : " + countryName);
        System.out.println("Country Code : " + countryCode);
        System.out.println("Jersey Number : " + jerseyNumber);
        System.out.println("Cricketer Name : " + cricketerName);

    }

}

public class Demo2 {

    public static void main(String[] args) {

       

        Cricket c2 = new Cricket();

        c2.jerseyNumber = 45;
        c2.cricketerName = "Rohit Sharma";

      
        System.out.println("----------------");

        c2.display();

    }

}
