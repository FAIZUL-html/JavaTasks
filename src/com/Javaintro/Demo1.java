package com.Javaintro;

 class Crick{

    // Static Variables
    static String countryName = "India";
    static String countryCode = "IND";
    // Instance Variables
    int jerseyNumber;
    String cricketerName;

    void display() {

        System.out.println("Country Name : " + countryName);
        System.out.println("Country Code : " + countryCode);
        System.out.println("Jersey Number : " + jerseyNumber);
        System.out.println("Cricketer Name : " + cricketerName);

    }

}

public class Demo1 {

    public static void main(String[] args) {

        Crick c1 = new Crick();

        c1.jerseyNumber = 18;
        c1.cricketerName = "Virat Kohli";

        Crick c2 = new Crick();

        c2.jerseyNumber = 45;
        c2.cricketerName = "Rohit Sharma";

        c1.display();

        System.out.println("----------------");

        c2.display();

    }

}
