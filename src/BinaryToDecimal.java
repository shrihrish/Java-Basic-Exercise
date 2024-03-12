import java.util.Scanner;

public class BinaryToDecimal {

	public static void main(String[] args) {
		
		System.out.println("Enter the Binary number");
		
		Scanner sc = new Scanner(System.in);
		
		long bin ,dec =0, j=1,rem;
		
		bin = sc.nextLong();
		while(bin !=0) {
			rem = bin % 10;
			dec = dec + rem * j;
			j = j*2;
			bin = bin / 10;
		}
		
		System.out.println("Decimal number " + dec);
		
	}

}
