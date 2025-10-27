//5. Reverse a number 
//o Input: Integer n 
//o Output: Reversed integer

package assignments;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any  number");
		int n = sc.nextInt();
		
		// Reverse the number
		int reversed =0;
		while(n>0) {
			int rem = n%10;
			reversed = reversed *10 + rem;
			n = n/10;
		}
		System.out.println("Reversed number is "+reversed);
		sc.close();
	}
}
