
import java.util.Arrays;
import java.util.List;

public class Java8Practice {

	public static void main(String[] args) {
		

		List<Integer> list =  Arrays.asList(23,54,87,23,5,1,85);
		
		System.out.println("List of numbers :" + list);
		
		Integer smallestnumber = list.stream().distinct().sorted().skip(4).findFirst().orElse(null);
		System.out.println(smallestnumber);
	}

}
