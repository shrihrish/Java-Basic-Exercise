
public class Charactercount {

	public static void main(String[] args) {
		
		String s = "Welcome to India";
		int count =0;
		
		char[] chararr = s.toCharArray();
		int size = chararr.length;
		
		for(int i=1;i<size-1;i++) {
			count++;
			
			
		}
		System.out.println(count);

	}

}
