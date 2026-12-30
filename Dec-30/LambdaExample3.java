import java.util.ArrayList;
import java.util.List;

public class LambdaExample3 {

	public static void main(String[] args) {
		List<String> list=new ArrayList<String>();  
        list.add("ankit");  
        list.add("mayank");  
        list.add("irfan");  
        list.add("jai");  
        list.add("Raman");
        list.add("Srikar");
        list.add("Sanvi");
        

      list.forEach(
    		  (n) -> System.out.println(n)
    		  );
	}
}
