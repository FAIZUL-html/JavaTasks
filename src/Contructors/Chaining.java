package Contructors;

public class Chaining {

	

	    int id;
	    String name;

	    Chaining() {
	        this(101, "Faizu");
	        System.out.println("No argument constructor");
	    }

	    Chaining(int id, String name) {
	        this.id = id;
	        this.name = name;
	        System.out.println("Parameterized constructor");
	    }

	    public static void main(String[] args) {
	        Chaining s1 = new Chaining();
	    }
	}


