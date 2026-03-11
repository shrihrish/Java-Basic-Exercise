
public class ReverseString {
	
	public static void main(String[] args) {
		
		String s = "Hrishabh";
		
		String rev = "";
		
		char[] chararr = s.toCharArray();
		
		for(int i =chararr.length-1;i>=0;i--) {
			
			rev = rev + chararr[i];
			
			
		}
		System.out.println(rev);
		if(s.equals(rev)) {
			System.out.println("String is palindrome");
		}
		else
			System.out.println("String is not palindrome");
	}
	
	
}
