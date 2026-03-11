import java.util.ArrayList;
import java.util.List;
//sort array element in ascending order
public class ListSorting {

	public static void main(String[] args) {
		int[] arr = {56,34,6,2,4,67};
		for(int i =1;i<arr.length;i++) {
			for(int j =i+1;j< arr.length;j++) {
				if(arr[i] < arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j]=temp;
				}
			}
			System.out.println(arr[i]);

		}
		
//		List<Integer> listOfElements = new ArrayList<Integer>();
//		listOfElements.add(45);
//		listOfElements.add(63);
//		listOfElements.add(5);
//		listOfElements.add(4);
//		listOfElements.add(12);
//		//List<Integer> listOfElements = List.of(33, 122, 8, 9);
//		for(int i = 0;i < listOfElements.size()-1; i++) {
//			for(int j = 0;j < listOfElements.size()-i-1;j++) {
//				if(listOfElements.get(j) > listOfElements.get(j+1)) {
//					int temp = listOfElements.get(j);
//					listOfElements.set(j, listOfElements.get(j+1));
//					listOfElements.set(j+1, temp);
//				}
//			}
//			
//		}
//		System.out.println(listOfElements);

	}

}
