//5. Find GCD and LCM of two numbers 
//o Input: a, b 
//o Output: GCD and LCM 

package assignments;

import java.util.Scanner;

public class GCDandLCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = a, y = b;  // 12 18

        // Find GCD using Euclidean Algorithm
        while (b != 0) {
            int temp = b; // temp = 18  12  6
            b = a % b;    // b    = 12  6   0
            a = temp;     // a    = 18  12  6 
        }
        int gcd = a;  //6

        // Find LCM using formula
        int lcm = (x * y) / gcd; //36

        System.out.println("GCD: " + gcd);
        System.out.println("LCM: " + lcm);

        sc.close();
    }
}

