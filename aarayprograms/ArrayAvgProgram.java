package aarayprograms;

public class ArrayAvgProgram {

	public static void main(String[] args) {
		int[] arr = {6,4,12,7,84,3};
		int arrsize = arr.length;
		int sum = 0;
		for(int i =0;i<arrsize;i++) {
			sum = sum +arr[i];
		}
		double avg = sum/arrsize;
		System.out.println(avg);

	}

}
