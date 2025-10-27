//Coding Challenges 
//2. Given an integer n, reverse its digits and return the reversed number. Ignore 
//leading zeros in the reversed result.

package assignments;

import java.util.Scanner;

public class Challange2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any  number");
		int n = sc.nextInt();
		
		// Reverse the number it automatically ignores leading 0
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
