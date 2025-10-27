//2. Print multiplication table of a number 
//o Input: Integer n 
//o Output: Table from n × 1 to n × 10

package assignments;

import java.util.Scanner;

public class Table {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number to pring its table");
		int n = sc.nextInt();
		
//		Print table
		for(int i=1; i<=10; i++) {
			System.out.println(n+" * "+i+" = "+n*i);
		}
		sc.close();
	}

}
