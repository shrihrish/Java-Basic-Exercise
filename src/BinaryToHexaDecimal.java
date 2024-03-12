import java.util.Scanner;

public class BinaryToHexaDecimal {

	public static void main(String[] args) {

		System.out.println("Enter the Binary number");
		
		Scanner sc =  new Scanner(System.in);
		int[] hexdec = new int[1000];
		int bin,i=1,j=0,dec =0,rem;
		bin = sc.nextInt();
		
 
		
		while(bin >0) {
			rem = bin % 2;
			dec = dec + rem * i;
			i = i *2;
			bin = bin / 10;
				
		}
		i=0;
		
		while(dec!=0) {
			hexdec[i] = dec % 16;
			dec = dec /16;
			i++;
		}
		
		System.out.print("Hexadecimal : " );
		for(j =i-1;j>=0;j--) {
			if(hexdec[j]>9) {
				System.out.print((char)(hexdec[j] + 55));
			}
			else {
				System.out.println(hexdec[j]);
			}
		}
		System.out.print("\n");
	}

}
