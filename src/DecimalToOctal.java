import java.util.Scanner;

public class DecimalToOctal {

	public static void main(String[] args) {
		
		int dec_num,quo,i=1,j,rem;
		int oct_num[] = new int[100];
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the decimal number");
		
	   dec_num  = sc.nextInt();
	   
	   quo = dec_num;
	   while(quo !=0) {
		   oct_num[i++] = quo%8;
		   quo = quo/8;
	   }
	   System.out.println("Octal number is : ");
	  for( j=i-1;j>0;j--) {
		System.out.print(oct_num[j]);
		
	  }
		System.out.print("\n");
		
	}

}
