/*
 * Practice: LeetCode 509 - Fibonacci Number, by recursion.
 * Fixed: this was a stub that returned 0 for every n above 1. fib() now returns
 * the real value and main prints a few terms.
 */
public class Fibonacci {
    public static void main(String[] args) {
        for (int i = 0; i <= 10; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
    }

    public static int fib(int n) {
        if (n < 2) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }
}
