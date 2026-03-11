import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class TestingProject {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		
		list.add(54);
		list.add(54);
		list.add(41);
		list.add(91);
		list.add(31);
		list.add(11);
		list.add(63);
		
		//distinct elements fetching
	//List<Integer>filteredlist = 	list.stream().anyMatch(e -> e.equals(e))).collect(Collectors.toList());
	
	//System.out.println(filteredlist);
	
		
		Set<Integer> set  = list.stream().filter(e -> Collections.frequency(list, e) > 1).collect(Collectors.toSet());
	System.out.println(set);
	}

}
