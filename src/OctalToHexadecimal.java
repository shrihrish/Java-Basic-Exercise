import java.util.Scanner;

public class OctalToHexadecimal {

	public static void main(String[] args) {

		System.out.println("Enter the Octal nmber");
		
		Scanner sc =  new Scanner(System.in);
		
		String octal,hexdec;
		int decimal;
		
		octal = sc.nextLine();
		
		decimal = Integer.parseInt(octal,8);
		
		hexdec = Integer.toHexString(decimal);
		
		System.out.print("Equivalent value for hexadecimal is : " + hexdec + " \n");
		 
		 
		 
		
		
	}

}
