import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		
		String s1 = "earth";
		String s2 = "heart";
		
		char[] chararr1 = s1.toCharArray();
		char[] chararr2 = s2.toCharArray();
		
		Arrays.sort(chararr1);
		Arrays.sort(chararr2);
		
		boolean result = Arrays.equals(chararr1,chararr2);
		
		if(result) {
			System.out.println("Strings are anagram");
		}
		else {
			System.out.println("Strings are not anagram");
		}

	}

}
