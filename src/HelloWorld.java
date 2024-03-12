import java.util.Scanner;

public class HelloWorld {

	public static void main(String[] args) {
		
		long binary1, binary2, multiply =0;
		
		int digit, factor = 1;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter two binary number");
		
		binary1 = sc.nextLong();
		binary2 = sc.nextLong();
		
		while(binary2 !=0) {
			digit = (int) (binary2%10);
			if(digit ==1) {
				binary1 = binary1 *factor;
				multiply = binaryproduct((int)binary1, (int)binary2);
			}
			else {
				binary1 = binary1 * factor;
			}
			binary2 = binary2/10;
			factor =10;
		}
		
		System.out.println("Product of two binary numbers " + multiply +  "\n");
		

	}

	static int binaryproduct(int binary1,int binary2) {
		
		int i=0,remainder =0;
		int[] sum  = new int[20];
		int binary_product_result = 0;
		
		while(binary1 !=0 || binary2 !=0) {
			sum[i++] = (binary1 % 10 + binary2 % 10 + remainder) % 2;
			remainder = (binary1 %10 + binary2%10 + remainder) /2;
			binary1 = binary1 /10;
			binary2 = binary2 /10;
			
		}
		
		if(remainder !=0) {
			sum[i++] =  remainder;
		}
		--i;
		while(i >=0) {
			binary_product_result = binary_product_result * 10 + sum[i--];
			
		}
		return binary_product_result;
	}
}
