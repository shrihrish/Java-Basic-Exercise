import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EveryThreeNoSquare {

	public static void main(String[] args) {
		List<Integer> list =  new ArrayList<>();
		
		list.add(3);
		list.add(6);
		list.add(5);
		list.add(34);
		list.add(45);
		list.add(32);
		list.add(67);
		list.add(26);
		list.add(31);
		list.add(23);
		
		
		
		List<Integer> result = IntStream.range(0, list.size()) .mapToObj(i -> ((i + 1) % 3 == 0) ? 
				list.get(i) * list.get(i) : list.get(i)) .collect(Collectors.toList());
		
		System.out.println(result);

	}

}
