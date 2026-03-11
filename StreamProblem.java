import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list1 = new ArrayList<Integer>();
		List<Integer> list2 = new ArrayList<Integer>();
		
		list1.add(1);
		list1.add(2);
		list1.add(3);
		list1.add(4);
		
		
		list2.add(3);
		list2.add(4);
		list2.add(5);
		
List<Integer> commonlist = list1.stream().distinct().filter(list2::contains).collect(Collectors.toList());
System.out.println(commonlist);


List<Integer> union = Stream.concat(list1.stream(), list2.stream()).distinct().collect(Collectors.toList());
		System.out.println(union);
		
Map<Integer,Long> frequency  = list1.stream().collect(Collectors.groupingBy(num -> num, Collectors.counting()));

frequency.forEach((key,value) -> System.out.println(key + " " + value));
	}

}
