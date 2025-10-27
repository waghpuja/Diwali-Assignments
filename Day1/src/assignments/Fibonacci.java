//4. Generate Fibonacci series up to n terms 
//o Input: Integer n 
//o Output: First n Fibonacci numbers
//The Fibonacci series is a sequence of numbers where each number is the sum of the two preceding ones. Starts with 0 and 1

package assignments;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number ");
		int n= sc.nextInt();
		
		//print Fibonacci series
		int a=0, b=1;
		System.out.print("Fibonacci series: "+a+" "+b);
		for(int i=2; i<n; i++) {
			int c=a+b;
			System.out.print(" "+c);
			a=b;
			b=c;
		}
	}

}
