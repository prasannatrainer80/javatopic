
interface IHello{
	void sayHello();
}

public class LambdaExample1 {

	public static void main(String[] args) {
		IHello obj = () -> {
			System.out.println("Welcome to Lambda Expressions...");
		};
		
		obj.sayHello();
	}
}
