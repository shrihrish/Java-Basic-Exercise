import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class FirstNonRepeatedCharater2 {
	
	
	
	
	public static void main(String[] args) {
		
	System.out.println(notRepeatedCharacter("swiss"));	
		
	}
	
	
	public static char notRepeatedCharacter(String s) {
		
		
		Map<Character,Integer> counts = new LinkedHashMap<Character,Integer>();
		
		for(char ch : s.toCharArray()) {
			counts.put(ch, counts.containsKey(ch) ? counts.get(ch) + 1 : 1);
		}
		
		for(Entry<Character,Integer> entry : counts.entrySet()) {
			if(entry.getValue() == 1) {
				return entry.getKey();
			}
		}
		throw new RuntimeException("didn't find any non repeated Character");
		
		
		
	}
	

}
