/*
 * Practice: LeetCode 342 - Power of Four, by recursion.
 * Fixed: the old version recomputed Math.pow(4, x) on every call and carried a
 * dead x == Integer.MAX_VALUE branch that could never be reached before
 * result > n returned false. It now multiplies the power by 4 as it recurses.
 */
public class PowerOf4 {
    public static void main(String[] args) {
        System.out.println(isPowerOfFour(1));
        System.out.println(isPowerOfFour(16));
        System.out.println(isPowerOfFour(5));
        System.out.println(isPowerOfFour(0));
    }

    public static boolean isPowerOfFour(int n) {
        if (n <= 0) {
            return false;
        }
        return check(1L, n);
    }

    static boolean check(long power, int n) {
        if (power > n) {
            return false;
        }
        if (power == n) {
            return true;
        }
        return check(power * 4, n);
    }
}
