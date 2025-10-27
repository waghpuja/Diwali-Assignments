//1. Addition of two numbers 
//o Input: a, b 
//o Output: a + b

package assignments;
import java.util.Scanner;

public class Addition {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter value of a and b to add");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		int sum = a+b;
		
		System.out.println("Addition of "+a+" and "+b+" is "+sum);
	}

}
