import java.util.ArrayList;
import java.util.*;
import java.util.List;

	 class IteratorExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(43);
		al.add(2);
		al.add(12);
		al.add(122);
		al.add(65);
		al.add(45);
		
		Iterator it = al.iterator(); 
		while(it.hasNext());
		{
			System.out.println(it.next());
		}
		
	}

}
