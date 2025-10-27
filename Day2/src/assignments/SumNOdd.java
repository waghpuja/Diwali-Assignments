//2. Sum of first n odd numbers 
//o Input: Integer n 
//o Output: Sum of first n odd numbers

// or sum=n*n

package assignments;

import java.util.Scanner;

public class SumNOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number ");
		int n= sc.nextInt();
		
		//Sum of first n even numbers
		int sum=0;
		
		for (int i = 1; i <= n; i++) {
            sum += 2 * i - 1; // ith even number
        }
		
//		sum= n*n; // using formula
		
		System.out.println("Sum of first "+n+" even numbers is "+sum);
		
		sc.close();
	}

}
