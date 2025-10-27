//4. Check if a number is an Armstrong number 
//o Input: Integer n 
//o Output: True if sum of digits raised to power equals number 

package assignments;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number n");
		int n= sc.nextInt();
		
		//Seperate digit cube it and add
		int original = n;
		int sum =0;
		while(n>0) {
			int rem = n%10;
			sum += rem * rem * rem;
			n = n/10;
		}
		System.out.println(sum);
		//check if sum = original number
		if(sum==original) {
			System.out.println("Number is Armstrong");
		}else {
			System.out.println("Number not is Armstrong");
		}
		sc.close();
	}

}
