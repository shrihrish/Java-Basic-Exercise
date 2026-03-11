
public class RemoveCharFromString {

	public static void main(String[] args) {
		
		
		String s = "Hrishabh";
		char ch = 'h';
		
//		char[] chararr = s.toCharArray();
//		
//		for(int i =0;i<chararr.length;i++) {
//			if(chararr != ch) {
//				chararr = chararr 
//			}
//			
//		}
		
		String newstring = s.replace(ch, ' ');
		
		System.out.println(newstring);
		
		

	}

}
