//1. Sum of first n even numbers 
//o Input: Integer n 
//o Output: Sum of first n even numbers

// or sum=n(n+1)

package assignments;

import java.util.Scanner;

public class SumNEven {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number ");
		int n= sc.nextInt();
		
		//Sum of first n even numbers
		int sum=0;
		
		for (int i = 1; i <= n; i++) {
            sum += 2 * i; // ith even number
        }
		
//		int sum= n*(n+1); // using formula
		
		System.out.println("Sum of first "+n+" even numbers is "+sum);
		
		sc.close();
	}

}
