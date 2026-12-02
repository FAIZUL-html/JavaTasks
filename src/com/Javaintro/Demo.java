package com.Javaintro;

class Cricketer {
    static String countryName;
    static String countryCode;

    int jerseyNumber;
    String cricketerName;

    // Runs ONCE when Cricketer is first initialized (when `new Cricketer()` is reached)
    static {
        countryName = "India";
        countryCode = "IND";
        System.out.println("Static block: initialized country info");

        Cricketer c1 = new Cricketer();
        c1.jerseyNumber = 18;
        c1.cricketerName = "Virat Kohli";
        c1.display();
    }

    void display() {
        System.out.println("Country Name : " + countryName);
        System.out.println("Country Code : " + countryCode);
        System.out.println("Jersey Number : " + jerseyNumber);
        System.out.println("Cricketer Name : " + cricketerName);
    }
}

public class Demo {
    public static void main(String[] args) {
        System.out.println("----------------");

        Cricketer c2 = new Cricketer();
        c2.jerseyNumber = 45;
        c2.cricketerName = "Rohit Sharma";
        c2.display();
    }
}