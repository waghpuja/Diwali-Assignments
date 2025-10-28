//Coding Challenges 
//4. You are given an integer array nums and an integer k. Rotate the array to the 
//right by k steps, where k is non-negative.

package challange;

public class challange4 {

	public static void main(String[] args) {
		int[] nums = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        k = k % nums.length;  // rotating n times gives same array

        //reverse entire array
        reverse(nums, 0, nums.length - 1);
        //first k elements
        reverse(nums, 0, k - 1);
        //remaining elements
        reverse(nums, k, nums.length - 1);

        // print result
        System.out.print("Rotated Array: ");
        for (int n : nums)
            System.out.print(n + " ");
    }

    // helper function
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
	}

}
