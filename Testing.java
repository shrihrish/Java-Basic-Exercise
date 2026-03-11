import java.util.ArrayList;

public class Testing {

	public static void main(String[] args) {
		
		String s = "zvvo";
		String newString = "";
		String output ="";
		ArrayList<Character> list = new ArrayList<>();
		
		for(int i=0 ; i<s.length();i++) {
			//char ch = s.charAt(i);
			
			for(int j=0; j<s.length();j++) {
				if(s.charAt(i) != s.charAt(j)) {
					output = output + s.charAt(i);
					//newString = s.charAt(j) ;
					
				}
				
			}
			
		}
		
		//list.add(newString);
		System.out.println(output);
	}
	

}


