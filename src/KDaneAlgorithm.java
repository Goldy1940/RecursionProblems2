/*
 * Practice: Kadane's algorithm - the largest sum of any contiguous subarray
 * (LeetCode 53), including the all-negative case.
 * Changed: the magic starting value -999999999 is now Integer.MIN_VALUE, so it
 * works whatever the input range. The class name keeps its original spelling
 * (Kadane) so the file name does not change.
 */
public class KDaneAlgorithm {
    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-5, -4, -1, -7, -8}));
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }

    static int maxSubArray(int[] nums) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i];
            if (currSum > maxSum) {
                maxSum = currSum;
            }
            if (currSum < 0) {
                currSum = 0; // a negative running sum can only hurt the next one
            }
        }
        return maxSum;
    }
}
