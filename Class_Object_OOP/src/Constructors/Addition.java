package Constructors;

public class Addition {
	

	    int a, b;

	    Addition(int x, int y) {
	        a = x;
	        b = y;
	    }

	    void calculate() {
	        System.out.println("Addition = " + (a + b));
	    }

	    public static void main(String[] args) {

	        Addition obj = new Addition(10, 20);
	        obj.calculate();
	    }
	

}

