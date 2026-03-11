package aarayprograms;

public class SortArrayNumericAndString {

	public static void main(String[] args) {
		
//		int[] arr = {5, 2, 9, 1, 3}; 
//		// Bubble Sort
//		int temp;
//		for (int i = 0; i < arr.length - 1; i++) { 
//			for (int j = 0; j < arr.length - i - 1; j++) { 
//				if (arr[j] > arr[j + 1]) { 
//					 temp = arr[j]; 
//					arr[j] = arr[j + 1]; 
//					arr[j + 1] = temp; 
//					
//					} 
//				
//			} 
//			
//			} 
//		
//		System.out.print("Sorted Numeric Array: "); 
//		for (int num : arr) { 
//			System.out.print(num + " "); 
//			}
//		
		
		String[] strarr = {"john","Alice","Bob","Daisy"};
		
		for(int i =0;i<strarr.length;i++) {
			for(int j =0;j < strarr.length-i-1;j++ ) {
				if(strarr[j].compareTo(strarr[j+1]) > 0) {
					String temp = strarr[j];
					strarr[j] = strarr[j+1];
					strarr[j+1] = temp;
				}
			}
		}
		System.out.println("Sprted string array : ");
		for(String n : strarr) {
			System.out.println(n + " ");
		}
		
				}
			}
		