import java.util.Scanner;

public class DecimalToHexadecimal {

	public static void main(String[] args) {
		
		int dec ,rem;
		
		String hexdec_num = "";
		
		char hex[] =  {'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
		
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("Enter decimal number");
		
		dec = sc.nextInt();
		
		while(dec > 0) {
			rem = dec %16;
			hexdec_num = hex[rem] + hexdec_num;
			dec = dec/16;
		}
		
		System.out.print("Hexadecimal Num : " +  hexdec_num);
		
	}

}
