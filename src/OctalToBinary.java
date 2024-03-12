import java.util.Scanner;

public class OctalToBinary {

	public static void main(String[] args) {

		System.out.print("Enter Octal number : ");
		
		Scanner sc =  new Scanner(System.in);
		
		int[] octnumvalue =  {0,1,10,11,100,101,110,111};
		
		
		long octnum, tempoctalnumber, bin,place;
		int rem;
		
		
		 octnum = sc.nextLong();
		 tempoctalnumber = octnum;
		 place =1;
		 bin = 0;
		 
		 while(tempoctalnumber != 0) {
			 rem =  (int)(tempoctalnumber % 10);
			bin = octnumvalue [rem]  * place +  bin;
			tempoctalnumber = tempoctalnumber / 10;
			place *= 1000;
			
		 }
		 
		 System.out.print("Equivalent binary value is : " + bin + "\n");
		
	}

}