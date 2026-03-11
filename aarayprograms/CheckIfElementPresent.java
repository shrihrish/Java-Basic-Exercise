package aarayprograms;

public class CheckIfElementPresent {
	

public static boolean ispresent(int[] arr, int element) {
	
	for(int i = 0 ;i <arr.length;i++) {
		if(element == arr[i]) {
			return true;
		}
		
}
	return false;
	
		}

	public static void main(String[] args) {
		
		int[] arr = {6,34,87,34,2,61,8,4};
		
		System.out.println(ispresent(arr,23));
		
		System.out.println(ispresent(arr,4));
	}


	
}