import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LaptopMain {

	public static void main(String[] args) {
		List<Laptop> list = new ArrayList<Laptop>();
		
		list.add(new Laptop(1,"Dell",27000f,4.3));
		list.add(new Laptop(2,"Mac",127000f,4.5));
		list.add(new Laptop(3,"Acer",24000f,4.1));
		list.add(new Laptop(4,"Lenovo",26000f,4.0));
		list.add(new Laptop(5,"HP",30000f,4.5));
		list.add(new Laptop(6,"fusitsu",32000f,4.3));
		list.add(new Laptop(6,"fusitsu",35000f,4.3));
		list.add(new Laptop(6,"iball",12000f,4.3));
		list.add(new Laptop(6,"IBM",82000f,4.3));
		list.add(new Laptop(6,"honor",22000f,4.3));
		list.add(new Laptop(6,"samsung",42000f,4.3));
		list.add(new Laptop(6,"msi",54000f,4.3));
		
		//filter the records
		//List<String> list2 = list.stream().filter(p -> p.rating> 4.3).map(p ->p.name).collect(Collectors.toList());
		
		//reduce operation
		Float totalprice = (list.stream().map(p -> p.price).reduce(0.0f,(sum, price)->sum+price)/2);  		
		System.out.println(totalprice);
		
	}

}
