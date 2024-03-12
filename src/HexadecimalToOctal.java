import java.util.Scanner;

public class HexadecimalToOctal {

	
	public static int hex_to_oct(String s) {
		String digits = "0123456789ABCDEF";
		s = s.toUpperCase();
		int val =0;
		
		for(int i=0;i< s.length();i++) {
			char ch = s.charAt(i);
			int d = digits.indexOf(ch);
			val = 16 * val + d;
		}
		return val;	
		
	}
		
	public static void main(String[] args) {

		System.out.println("Enter the  hexadecimal numner");
		
		String hexdec;
		int  dec,i=1,j;
		int[] oct =  new int[100];
		
		Scanner sc = new Scanner(System.in);
		
		hexdec = sc.nextLine();
		
       dec = hex_to_oct(hexdec);
       while(dec != 0 ) {
    	   oct[i++] = dec % 8;
    	   dec = dec / 8;
    	   
       }
		
		System.out.print("Equivalent value of octal number is : ");
		
		for(j =i-1;j>0;j--) {
			System.out.print(oct[j]);
		}
		
		  System.out.print("\n");			
	}

}
