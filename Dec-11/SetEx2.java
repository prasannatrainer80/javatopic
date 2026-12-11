import java.util.LinkedHashSet;
import java.util.Set;

public class SetEx2 {

	public static void main(String[] args) {
		Set names = new LinkedHashSet();
		names.add("Raj");
		names.add("Sagar");
		names.add("Vaishnavi");
		names.add("Nishitha");
		names.add("Manoj");
		names.add("Raj");
		names.add("Sagar");
		names.add("Vaishnavi");
		names.add("Nishitha");
		names.add("Manoj");
		names.add("Raj");
		names.add("Sagar");
		names.add("Vaishnavi");
		names.add("Nishitha");
		names.add("Manoj");
		names.add("Raj");
		names.add("Sagar");
		names.add("Vaishnavi");
		names.add("Nishitha");
		names.add("Manoj");
		System.out.println("Names Are  ");
		for (Object ob : names) {
			System.out.println(ob);
		}
	}
}
