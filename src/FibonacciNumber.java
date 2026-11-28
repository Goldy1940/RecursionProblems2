/*
 * Practice: LeetCode 509 - Fibonacci Number, with a public fib() wrapper around
 * a private recursive helper (the shape LeetCode asks for).
 * Correct as written; only formatting was tidied.
 */
public class FibonacciNumber {
    public static void main(String[] args) {
        System.out.println(fib(6));
    }

    public static int fib(int n) {
        return ans(n);
    }

    static int ans(int n) {
        if (n < 2) {
            return n;
        }
        return ans(n - 1) + ans(n - 2);
    }
}
