//3. Check if a number is a palindrome 
//o Input: Integer n 
//o Output: True if reversed number equals original

package assignments;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number n");
		int n= sc.nextInt();
		
		//To reverse the number
		int original = n;
		int rev =0;
		while(n>0) {
			int rem = n%10;
			rev = rev*10 + rem;
			n = n/10;
		}
		
		//check if reverse = original number
		if(rev==original) {
			System.out.println("Number is palindrome");
		}else {
			System.out.println("Number not is palindrome");
		}
		sc.close();
	}

}
