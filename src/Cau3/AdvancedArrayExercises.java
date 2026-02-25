package Cau3;
import java.util.Arrays;

public class AdvancedArrayExercises {

    public static void main(String[] args) {
        AdvancedArrayExercises solver = new AdvancedArrayExercises();

        int[] arr21 = {1, 2, 3, 4, 5};
        solver.rotate(arr21, 2);
        System.out.println(Arrays.toString(arr21));

        int[] arr22 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(solver.maxSubArray(arr22));

        int[] arr31 = {1, 2, 3, 7, 5};
        solver.findSubarrayWithSum(arr31, 12);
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

    public void findSubarrayWithSum(int[] arr, int s) {
        int start = 0;
        int currentSum = 0;

        for (int end = 0; end < arr.length; end++) {
            currentSum += arr[end];

            while (currentSum > s && start < end) {
                currentSum -= arr[start];
                start++;
            }

            if (currentSum == s) {
                System.out.println("[" + start + ", " + end + "]");
                return;
            }
        }
        System.out.println("-1");
    }
}