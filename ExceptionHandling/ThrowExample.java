package ExceptionHandling;

public class ThrowExample {
	
	public static void divideByZero() {
		throw new ArithmeticException("Trying to divide by zero");
	}

	public static void main(String[] args) {
		divideByZero();
		

	}

}
