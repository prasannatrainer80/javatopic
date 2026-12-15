import java.util.SortedSet;
import java.util.TreeSet;

public class SortExample1 {
	public static void main(String[] args) {
		SortedSet names = new TreeSet();
		names.add("Pavan");
		names.add("Harshitha");
		names.add("Sagar");
		names.add("Keerthi");
		names.add("Matin");
		names.add("Sekhar");
		System.out.println("Data  ");
		for (Object ob : names) {
			System.out.println(ob);
		}
	}
}
