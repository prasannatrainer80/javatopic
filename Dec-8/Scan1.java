import java.util.Scanner;

public class Scan1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a, b, c;
		System.out.println("Enter 2 Numbers   ");
		a = sc.nextInt();
		b = sc.nextInt();
		c = a + b;
		System.out.println("Sum is   " +c);
		c = a - b;
		System.out.println("Sub is   " +c);
		c = a * b;
		System.out.println("Mult is  " +c);
	}
}
