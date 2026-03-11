
public class MaxInArray {

	public static void main(String[] args) {
		
		int[] arr =  {4,589,34,3,67};
		
		for(int i=0;i<arr.length;i++) {
			for(int j = i+1;j < arr.length;j++) {
			if(arr[i] < arr[j]) {
				int temp =  arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				
				
			}
			System.out.println("Largest in array : " + arr[i] );
			
			}
			
			
			}
		
		
		}
	
	}


