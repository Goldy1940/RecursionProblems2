/*
 * Practice: print a right-angled triangle of stars with recursion
 * (r = rows left, c = stars printed so far).
 * Correct as written; only formatting was tidied.
 */
public class Pattern {
    public static void main(String[] args) {
        triangle(4, 0);
    }

    static void triangle(int r, int c) {
        if (r == 0) {
            return;
        }
        if (c < r) {
            System.out.print("*");
            triangle(r, c + 1);
        } else {
            System.out.println();
            triangle(r - 1, 0);
        }
    }
}
