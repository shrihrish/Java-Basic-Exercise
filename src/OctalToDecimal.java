import java.util.Scanner;

public class OctalToDecimal {

	public static void main(String[] args) {

		System.out.print("Enter Octal number : ");
		
		Scanner sc =  new Scanner(System.in);
		
		long oct,dec=0,i=0;
		
		 oct = sc.nextLong();
		 
		 while(oct != 0) {
			 dec = (long)(dec + (oct% 10) * Math.pow(8, i++));
			 oct = oct / 10;
			 
		 }
		 
		 System.out.print("Equivalent dec value is : " + dec + "\n");
		
	}

}