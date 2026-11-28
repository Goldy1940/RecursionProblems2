/*
 * Practice: LeetCode 41 - First Missing Positive, in O(n) time and O(1) space:
 * values outside 1..n become 1, then each value marks its own slot negative.
 * Fixed: the "out of range" test was nums[i] < 0, so a 0 was left in place and
 * the marking loop then computed index -1 and threw
 * ArrayIndexOutOfBoundsException. It is now nums[i] <= 0, the method is static
 * like the rest of the file, and main has test cases.
 */
public class FirstMissingPositive {
    public static void main(String[] args) {
        System.out.println(firstMissingPositive(new int[]{3, 4, -1, 1}));
        System.out.println(firstMissingPositive(new int[]{1, 2, 0}));
        System.out.println(firstMissingPositive(new int[]{7, 8, 9, 11, 12}));
    }

    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;

        boolean contains1 = false;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                contains1 = true;
            }
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = 1;
            }
        }
        if (!contains1) {
            return 1;
        }

        // a negative value at index i means "i + 1 is present"
        for (int i = 0; i < n; i++) {
            int index = Math.abs(nums[i]) - 1;
            if (nums[index] > 0) {
                nums[index] = -nums[index];
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }
        return n + 1;
    }
}
