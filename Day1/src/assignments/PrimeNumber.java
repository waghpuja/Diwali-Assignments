//package AssignmentD1;
//
//public class PrimeNumber {
//
//	public static boolean isPrime(int n) {
//		for(int i=2; i<n; i++) {
//			if(n%i==0) {
//				return false;
//			}
//		}
//		return true;	
//	}
//	
//	public static void main(String[] args) {
//		System.out.println(args[0]);
//		if(args.length<=0) {
//			System.out.println("Error: Please enter 1 argument");
//		}else {
//			if(isPrime(Integer.parseInt(args[0]))) {
//				System.out.println(args[0]+ "Number is prime");
//			}else {
//				System.out.println(args[0]+ "Number is not prime");
//			}
//		}	 
//	}
//}
//-----------------------------------------------------------------------------
//1. Check if a number is prime 
//o Input: Integer n 
//o Output: True if prime, False otherwise

package assignments;

import java.util.Scanner;

public class PrimeNumber {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number");
		int n = sc.nextInt();
		
		//to find if number is prime or not
		boolean isPrime=true;
		
		for(int i=2; i<n; i++) {
			if(n%i==0) {
				isPrime=false;
				break;
			}
		}
		
		if(isPrime) {
			System.out.println(n+ " is prime");
		}else {
			System.out.println(n+ " is not prime");
		}
	}
}
