//4. Sum of digits of a number 
//o Input: Integer n 
//o Output: Sum of all digits 

package assignments;

import java.util.Scanner;

public class SumDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number n");
		int n= sc.nextInt();
		
		//Separate digit and add
		int original = n;
		int sum =0;
		while(n>0) {
			int rem = n%10;
			sum += rem;
			n = n/10;
		}
		System.out.println("Sum of digits of a number is "+sum);
		
		sc.close();
	}

}
