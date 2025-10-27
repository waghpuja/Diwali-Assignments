//2. Generate all prime numbers up to n 
//o Input: Integer n 
//o Output: List of primes ≤ n 

package assignments;

import java.util.Scanner;

public class NPrimeNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter upper limit to print prime numbers");
		int n = sc.nextInt();
		
		//to print Prime numbers up to n
		for(int i=2; i<=n; i++) {
			boolean isPrime=true;
			for(int j=2; j<i; j++) {
				if(i%j == 0) {
					isPrime= false;
					break;
				}
			}
			if(isPrime) {
				System.out.print(i+ " ");
			}
		}
		sc.close();
	}
}
