//5. You are given two sorted arrays nums1 and nums2. Your task is to merge them 
//into a single array sorted in non-decreasing order 

package challange;

public class MergeArray {
    public static void main(String[] args) {
        int[] nums1 = {1, 3, 5, 7};
        int[] nums2 = {2, 4, 6, 8, 10};

        int n1 = nums1.length, n2 = nums2.length;
        int[] merged = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        // Merge until one array ends
        while (i < n1 && j < n2) {
            if (nums1[i] <= nums2[j]) {
                merged[k++] = nums1[i++];
            } else {
                merged[k++] = nums2[j++];
            }
        }

        // Copy remaining elements from nums1
        while (i < n1) {
            merged[k++] = nums1[i++];
        }

        // Copy remaining elements from nums2
        while (j < n2) {
            merged[k++] = nums2[j++];
        }

        // Print merged array
        System.out.print("Merged Sorted Array: ");
        for (int x : merged) {
            System.out.print(x + " ");
        }
    }
}
