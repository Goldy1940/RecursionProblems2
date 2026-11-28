/*
 * Practice: Tower of Hanoi - move n disks from tower t1 to t2 using t3, printing
 * each move.
 * Fixed: toh() had no base case and only one of the two recursive calls, so it
 * recursed forever and ended in a StackOverflowError. The base case and the
 * second call are back, and main now runs it with 3 disks.
 */
public class TowerOfHanoi {
    public static void main(String[] args) {
        toh(3, 1, 2, 3);
    }

    public static void toh(int n, int t1, int t2, int t3) {
        if (n == 0) {
            return;
        }
        // move the top n-1 disks out of the way, onto the spare tower
        toh(n - 1, t1, t3, t2);
        System.out.println(n + " [" + t1 + " -> " + t2 + "]");
        // bring them back on top of disk n
        toh(n - 1, t3, t2, t1);
    }
}
