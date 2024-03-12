import java.util.Scanner;

public class HexadecimalToBinary {
	
	public static int hex_to_binary(String s) {
		String digit = "0123456789ABCDEF";
		s = s.toUpperCase();
		int val =0;
		
		for(int i=0;i< s.length();i++) {
			char ch = s.charAt(i);
			int d = digit.indexOf(ch);
			val = 16 * val + d;
		}
		return val;
		
	}

	public static void main(String[] args) {

		System.out.println("Enter the hexadecimal number");
		
		Scanner sc =  new Scanner(System.in);
		
		String hexdec;
		hexdec = sc.nextLine();
		
		int decimal,i=1,j;
		int[] bin_num =  new int[100];
		
		decimal = hex_to_binary(hexdec);
		
		while(decimal != 0) {
			bin_num[i++] = decimal % 2;
			decimal = decimal / 2;
				
		}
		System.out.print("Equivalent Binary is : ");
		 for(j= i-1 ; j>0; j--) {
			 System.out.print(bin_num[j]);
		 }
		 
		 System.out.print("\n");
		
	}

}
