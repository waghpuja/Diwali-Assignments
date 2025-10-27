//3. Calculate factorial of a number 
//o Input: Integer n 
//o Output: n! (e.g., 5! = 120) 

package assignments;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Number to find factorial");
		int n = sc.nextInt();
		
		//To find factorial of a number
		int fact = 1;
		for(int i=1; i<=n; i++) {
			fact = fact * i;
		}
		System.out.println("Factorial of "+n+" is "+fact);
		sc.close();
	}

}
