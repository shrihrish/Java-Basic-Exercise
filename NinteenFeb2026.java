import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class NinteenFeb2026 {

	public static void main(String[] args) {

		int[] arr = {56,23,65,54,98,87,91,24,82};
		int max = arr[0];
		for(int i=1;i<arr.length;i++) {
				if(arr[i] > max) {
					max = arr[i];
				}
		}
		System.out.println("max : " + max);

	}

}
