import java.util.HashSet;
import java.util.Set;

public class SetExample1 {
	public static void main(String[] args) {
		Set names = new HashSet();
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
