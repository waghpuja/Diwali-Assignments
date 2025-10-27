//5. Check if a number is even or odd 
//o Input: Integer n 
//o Output: "Even" or "Odd"

package assignments;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number");
		int n = sc.nextInt();
		
		if(n%2==0) {
			System.out.println("Number is Even");
		}else{
			System.out.println("Number is Odd");
		}
	}

}
