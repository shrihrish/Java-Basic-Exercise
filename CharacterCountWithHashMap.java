import java.util.HashMap;
import java.util.Map;

public class CharacterCountWithHashMap {

	public static void main(String[] args) {
		
		String input = "Hrishabh";
		int startingvalue =1;
		
		Map<Character,Integer> charWithCount = new HashMap<>();
		
		for(Character ch : input.toCharArray()) {
			if(charWithCount.containsKey(ch)) {
				charWithCount.put(ch, charWithCount.get(ch) + 1);
			}
			else {
				charWithCount.put(ch, startingvalue);
			}
		}
		
for(Character inputchar : charWithCount.keySet()) {
	Integer count  = charWithCount.get(inputchar);
	System.out.println(inputchar + " : " + count);
}
	}

}
