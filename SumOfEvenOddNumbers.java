import java.util.Arrays;
import java.util.List;

public class SumOfEvenOddNumbers {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(34,98,78,45,23,21,6);
		
		System.out.println("List of numbers: " + list );

		int sumofevens = list.stream().filter(i -> i%2 ==0).mapToInt(Integer::intValue).sum();
		
		System.out.println("Sum of evens : " + sumofevens);
		
		int sumofodds = list.stream().filter(i -> i %2 !=0).mapToInt(Integer::intValue).sum();

		System.out.println("sum of odds : " + sumofodds);
		

	}

}
