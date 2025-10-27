//3. Print number pattern (e.g., triangle, pyramid) 
//o Input: Rows r 
//o Output: Pattern using loops
//Pascal triangle num = num * (i-j) / (j+1)
//    1
//   1 1
//  1 2 1
// 1 3 3 1
//1 4 6 4 1


package assignments;

import java.util.Scanner;

public class Pattern {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of rows");
		int r = sc.nextInt();
		//Pascal triangle
		for(int i=0; i<r; i++) {
			
			//Print spaces
			for(int s=0; s<r-i; s++) {
				System.out.print(" ");
			}
			//Print numbers
			int num=1;
			for(int j=0; j<=i; j++) {
				System.out.print(num+" ");
				num = num * (i-j)/(j+1);
			}
			
			System.out.println();
		}
	}

}
