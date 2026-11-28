/*
 * Practice: LeetCode 1837 - Sum of Digits in Base K.
 * Correct as written; the logic now sits in a method that returns the sum
 * instead of printing it, so it can be tested.
 */
public class SumOfDigitsinBaseK {
    public static void main(String[] args) {
        System.out.println(sumBase(34, 6));
        System.out.println(sumBase(10, 10));
    }

    static int sumBase(int n, int k) {
        int sum = 0;
        while (n > 0) {
            sum += n % k;
            n /= k;
        }
        return sum;
    }
}
