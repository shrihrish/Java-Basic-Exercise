
public class MethodOverloadingExample {

	
	public void methodTest(Object object) {
		System.out.println("calling object method");
	}
	
	public void methodTest(String str) {
		System.out.println("calling string method");

	}
	
	
	public static void main(String[] args) {
		MethodOverloadingExample met =  new MethodOverloadingExample();
		met.methodTest(null);
	}

}
