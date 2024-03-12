import java.util.Scanner;

public class BinaryToOctal {

	public static void main(String[] args) {

		System.out.println("Enter the Binary Number");
		
		Scanner sc = new Scanner(System.in);
		
		int bin,bin1,quo,rem,dec=0,i=1,j;
		int[] oct = new int[1000];
		
		bin = sc.nextInt();
		
		bin1 =bin;
		
		while(bin > 0) {
			rem = bin % 10;
			dec = dec + rem * i;
			i = i *2;
			bin = bin / 10;
			
		}
		i =1;
		quo = dec;
		
		while(quo > 0) {
			oct[i++] = quo % 8;
			quo = quo /8;
			
		}
		
		System.out.println("Equivalent cotal number value is : " + bin1 + " is : ");
		for(j =i-1;j>0;j--) {
			System.out.print(oct[j]);
		}
		System.out.print("\n");
	}

}
