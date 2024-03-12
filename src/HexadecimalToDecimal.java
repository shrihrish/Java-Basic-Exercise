import java.util.Scanner;

public class HexadecimalToDecimal {
	
	public static int hex_to_dec(String s) {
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

		System.out.println("Enter the Hexadecimal number");
		
		String hexdec;
		int dec;
		
		Scanner sc =  new Scanner(System.in);
		
		hexdec = sc.nextLine();
		
		dec = hex_to_dec(hexdec);
		
		System.out.println("Equivalent value of decomal number is : " + dec);
	}

}
