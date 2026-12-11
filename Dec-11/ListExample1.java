import java.util.ArrayList;
import java.util.List;

public class ListExample1 {

	public static void main(String[] args) {
		List names = new ArrayList();
		names.add("Raj");
		names.add("Sagar");
		names.add("Vaishnavi");
		names.add("Nishitha");
		names.add("Manoj");
		
		System.out.println("Names Are  ");
		for (Object object : names) {
			System.out.println(object);
		}
	}
}
