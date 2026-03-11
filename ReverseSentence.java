
public class ReverseSentence {

	public static void main(String[] args) {
		
		 String str = "Hrishabh is a good boy";
		 
		String reverse = " ";
		 
		String[] sentencearr =  str.split("//s");
				 
		 System.out.println(sentencearr);
		 
		 
		 for(int i = sentencearr.length - 1 ; i >= 0 ; i --) {
			 reverse = reverse + sentencearr[i];
			 
		 }
		 System.out.println(reverse);

	}

}
