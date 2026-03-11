package Java8Programs;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


class Product {

	private String name;
	
	
	
public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public Product(int i, String name) {
		// TODO Auto-generated constructor stub
		
		
	}
	
	
}
public class StreamAPIExample {

	public static void main(String[] args) {
		
	List<Integer> list  = Arrays.asList(13,68,-25,2,19,4);
	
	list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
	System.out.println(	list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()));

//	
//		
//		List<Integer> evenSquares = list.stream().filter(n -> n%2==0).map(n->n*n).collect(Collectors.toList());
//
//		System.out.println(evenSquares);
		//--------------------------------------
//		String[] arr = { "mango","papaya","banana"};
//		
//		String[] result = Arrays.stream(arr).sorted().toArray(String[]::new);
//		System.out.println(Arrays.toString(result));
		
//		List<Product> productList = Arrays.asList(new Product(23, "potatoes"),
//				  new Product(14, "orange"), new Product(13, "lemon"),
//				  new Product(23, "bread"), new Product(13, "sugar"));
//		
//		List<String> collectorCollection = productList.stream().map(Product::getName).collect(Collectors.toList());	
//		
//		System.out.println(collectorCollection);
//			
//		double averagePrice = productList.stream()
//				  .collect(Collectors.averagingInt(Product::getPrice));
				
	}

}
