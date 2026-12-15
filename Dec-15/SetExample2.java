import java.util.LinkedHashSet;
import java.util.Set;

public class SetExample2 {

	public static void main(String[] args) {
		Set names = new LinkedHashSet();
		names.add("Pavan");
		names.add("Harshitha");
		names.add("Sagar");
		names.add("Keerthi");
		names.add("Matin");
		names.add("Pavan");
		names.add("Harshitha");
		names.add("Sagar");
		names.add("Keerthi");
		names.add("Pavan");
		names.add("Harshitha");
		names.add("Sagar");
		names.add("Keerthi");
		names.add("Harshitha");
		names.add("Sagar");
		names.add("Keerthi");
		names.add("Matin");
		names.add("Harshitha");
		names.add("Sagar");
		names.add("Keerthi");
		names.add("Matin");
		names.add("Harshitha");
		names.add("Sagar");
		names.add("Keerthi");
		names.add("Matin");
		
		System.out.println("Names Are  ");
		for (Object ob : names) {
			System.out.println(ob);
		}
	}
}
