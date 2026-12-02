package com.Methods;
//public class Blocks {
//
//    {
//       System.out.println("Static Block 3");
//   }
//	
//    static {
//        System.out.println("Static Block 1");
//    }
//    
//
//    static {
//        System.out.println("Static Block 2");
//    }
//    
//
//    public static void main(String[] args) {
//    	 Blocks b1 = new Blocks();
//    	 Blocks b2 = new Blocks();
//    	 System.out.println("Main Method");
//
//
//       
//        
//        
//    }
//   
//}

// public class Blocks {
//
//    {
//        System.out.println("Instance Block");
//    }
//
//    Blocks() {
//        System.out.println("Constructor");
//    }
//
//    public static void main(String[] args) {// The Blocks() is automatically calling whenever the new object is created with the class name.
//
//        Blocks s1 = new Blocks();
//
//        Blocks s2 = new Blocks();
//    }
//}

//public class Blocks {
//
//    {
//        System.out.println("Instance Block 1");
//    }
//
//    {
//        System.out.println("Instance Block 2");
//    }
//
//    Blocks() {
//        System.out.println("Constructor");
//    }
//
//    public static void main(String[] args) {
//
//        Blocks t1 = new Blocks();
//
//        System.out.println("----------");
//
//        Blocks t2 = new Blocks();
//    }
//}




// public class Blocks {
//    static String country = "India";
//    int jerseyNumber;
//    String name;
//
//    static {
//        // ❌ Compile error if written directly:
//        // jerseyNumber = 18;
//
//        // ✅ Allowed via an explicit object reference:
//        Blocks temp = new Blocks();
//        temp.jerseyNumber = 18;
//        System.out.println("Static block set via object: " + temp.jerseyNumber);
//    }
//
//    {
//        // ✅ Allowed directly because an instance is being created right now:
//        jerseyNumber = 45;
//        name = "Default Player";
//        System.out.println("Instance block set directly: jersey=" + jerseyNumber + ", name=" + name);
//    }

//    Blocks() {
//        System.out.println("Constructor finished: jersey=" + jerseyNumber + ", name=" + name);
//    }
//
//    public static void main(String[] args) {
//        Blocks p = new Blocks();
//    }
//}


public class Employee {

    static {
        System.out.println("Database Driver Loading" +"/n");
    }

    {
        System.out.println("Initializing Employee Details");
    }

    Employee() {
        System.out.println("Employee Object Created");
    }

    public static void main(String[] args) {

        Employee e1 = new Employee();

        System.out.println("----------");

        Employee e2 = new Employee();
    }
}





