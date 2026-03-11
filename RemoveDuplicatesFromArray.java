import java.util.Arrays;

public class RemoveDuplicatesFromArray {

	public static void main(String[] args) {
		
		int[] arr = {34,56,78,9,9,6534,2,334,667,34,45,7};
		
	Arrays.sort(arr);
	
	int[] temp = new int[arr.length];
	int j = 0;
	for(int i = 0; i < arr.length-1; i++) {
		if(arr[i] != arr[i+1]) {
		temp[j++]	= arr[i];
		}
	}
	
temp[j++] =  arr[arr.length -1];

int[] result =  new int[j];
for(int i=0;i < j;i++) {
	result[i] = temp[i];
	
}
System.out.println(Arrays.toString(result));
	}

}
