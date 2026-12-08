import java.util.ArrayList;
import java.util.List;

public class Prog1 {

	public static void main(String[] args) {
		List names = new ArrayList();
		names.add("Shirisha");
		names.add("Manju");
		names.add("Vaishnavi");
		names.add("Sai Kiran");
		names.add("Nithin");
		names.add("Chatrapathi");
		names.add("Anjana");
		
		System.out.println("Collections Data  ");
		for (Object ob : names) {
			System.out.println(ob);
		}
		
		names.add(2, "Abdur");

		System.out.println("List After Insert Operation  ");
		for (Object ob : names) {
			System.out.println(ob);
		}
		
		names.remove(2);
		System.out.println("List After Delete Operation By Index  ");
		for (Object ob : names) {
			System.out.println(ob);
		}
		
		names.remove("Manju");
		System.out.println("List After Delete Operation By Object Name");
		
		for (Object ob : names) {
			System.out.println(ob);
		}
	}
}
