//Coding Challenges 
//3. You are given an array of size n that contains distinct numbers from 0 to n. Your 
//task is to find the one number that is missing from the array. 

package assignments;

public class Challange3 {

	    public static void main(String[] args) {
	        int[] arr = {0, 1, 3, 4, 5, 2, 7, 6, 10, 8}; 
	        int n = arr.length; 

	        // Calculate sum of numbers from 0 to n
	        int totalSum = n * (n + 1) / 2;

	        // Calculate sum of array elements
	        int arrSum = 0;
	        for (int i = 0; i < n; i++) {
	            arrSum += arr[i];
	        }

	        int missing = totalSum - arrSum;
	        System.out.println("Missing number is: "+missing);
	    }

}
