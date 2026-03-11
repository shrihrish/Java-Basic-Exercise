
public class ArrayExample {

	public static void main(String[] args) {

		// CHARACTER COUNT

		String s = "hrishabh";
		
		int count=1;

		char[] chararr = s.toCharArray();
	int	chararrsize = chararr.length;

		for (int i = 0; i < chararrsize; i++) {
		
			for (int j = i + 1; j < chararrsize; j++) {

				if (chararr[i] == chararr[j]) {
					count++;
					chararr[j] = '0';
				}
				

			}
		}
		System.out.println("Characters and their corresponding frequencies");
		for (int i = 0; i < chararr.length; i++) {
			if (chararr[i] != ' ' && chararr[i] != '0')
				System.out.println("character is " + chararr[i] + " count is " + count);
		}

	}
}


