package Java8Programs;
import java.util.*;
import java.util.stream.Collectors;

public class StreamAPIExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list  = Arrays.asList(1,2,3,4,5,6,7);
		
		List<Integer> evenSquares = list.stream().filter(n -> n%2==0).map(n->n*n).collect(Collectors.toList());

		System.out.println(evenSquares);
	}

}
