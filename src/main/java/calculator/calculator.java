package calculator;

public class calculator {
	public static void main(String[] args) {

        int a = 10;
        int b = 5;

        // Addition
        int sum = a + b;
        System.out.println("Addition = " + sum);

        // Subtraction
        int difference = a - b;
        System.out.println("Subtraction = " + difference);
        
        
        
    }
	public boolean isPositive(int number) {
	    if (number > 0) {
	        return true;
	    } else if (number < 0) {
	        return false;
	    } else if (number > 0) {
	        return true;
	    } else {
	        return false;
	    }
	}

}
