import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Example {

	public static void main(String[] args) {

		List<String> list =  Arrays.asList("asd","asdasd","asdasd","asdasd","qwdqwd");
		
		
		
		System.out.println(list.stream().distinct().collect(Collectors.toList()));
		
		//System.out.println(s.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));
	}

}
