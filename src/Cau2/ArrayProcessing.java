package  Cau2;
import java.util.Arrays;

public class ArrayProcessing {

    public static void main(String[] args) {
        ArrayProcessing ap = new ArrayProcessing();
        int[] arr1 = {1, 2, 3, 4, 5};
        ap.rotate(arr1, 2);
        System.out.println("Rotate result: " + Arrays.toString(arr1));
        int[] arr2 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Max subarray sum: " + ap.maxSubArray(arr2));
    }
    public void rotate(int[] nums, int k) {
        if (nums == null || nums.length == 0) return;

        int n = nums.length;
        k = k % n;
        if (k == 0) return;

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
    public int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int maxSoFar = nums[0];
        int currentMax = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentMax = Math.max(nums[i], currentMax + nums[i]);
            maxSoFar = Math.max(maxSoFar, currentMax);
        }

        return maxSoFar;
    }
}