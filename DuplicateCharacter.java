
public class DuplicateCharacter {

	public static void main(String[] args) {
		

		String str = "hrishabh";
		char ch = ' ';
		int count=0;
		char[] chararr = str.toCharArray();
		
		for(int i=0;i<str.length()-1;i++) {
			for(int j =i+1;j<str.length();j++) {
			if(str.charAt(i) == str.charAt(j))
				count++;
				
			ch = str.charAt(j);
			
			}
			
			
			
		}
		
		System.out.println("ch : " + ch + " count of character ;" + count  );
		
	}

}
