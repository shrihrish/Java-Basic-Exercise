@FunctionalInterface
interface Lambda {
	String say(String message);
}
public class LambdaExample{

	public static void main(String[] args) {
	
		Lambda le = (message) -> {
			String s1 = "Hello";
			String s2 = s1 + message;
			return s2;
			
		};
		System.out.println(le.say("Hrishabh"));
		
		
	}

}
