import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String[] args) {
		int dec_num, quo,i=1,j;
		
		int[] bin_num = new int[100];
		
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the decimal number");
		 dec_num = sc.nextInt();
		 
		 quo = dec_num;
		 while(quo!=0) {
			 bin_num[i++] = quo%2;
			 quo = quo/2;
			 
		 }
		 System.out.println("Binary number is: ");
		 for(j=i-1;j>0;j--) {
			 System.out.print(bin_num[j]);
		 }
		 System.out.print("\n");
		
	}

}
