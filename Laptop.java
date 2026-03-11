import java.util.*;

 class Laptop {
	int id;
	String name;
	float price;
	double rating;
	public Laptop(int id, String name, float price,double rating) {
	
		this.id = id;
		this.name = name;
		this.price = price;
		this.rating = rating;
	}
	@Override
	public String toString() {
		return "Laptop [id=" + id + ", name=" + name + ", price=" + price + ",rating=" + rating + "]";
	}
	
	

}
