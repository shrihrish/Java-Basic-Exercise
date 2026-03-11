import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Hrishabh {

	public static void main(String[] args) {
		
		
	int [] arr = {43,6,43,86,42};
	
	List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());
	
	Set<Integer> duplicates = list.stream().collect(Collectors.groupingBy(e -> e, Collectors.counting())).
		entrySet().stream().filter(entry-> entry.getValue() > 1).map(Map.Entry::getKey).collect(Collectors.toSet());
	
	System.out.println("duplicates : " + duplicates);
		
	
	
	int i = 123;
	System.out.println(String.valueOf(i).charAt(i));

	}

}
