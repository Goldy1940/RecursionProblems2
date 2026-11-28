/*
 * Practice: list every way to climb n stairs when each move is 1, 2 or 3 steps.
 * Fixed: this was a stub - main printed "Hello" and the method was commented out.
 * getStairPaths() is now implemented and main prints the paths for n = 3.
 */
import java.util.ArrayList;

public class GetStairPaths {
    public static void main(String[] args) {
        System.out.println(getStairPaths(3));
    }

    static ArrayList<String> getStairPaths(int n) {
        if (n == 0) {
            ArrayList<String> base = new ArrayList<>();
            base.add("");
            return base;
        }
        if (n < 0) {
            return new ArrayList<>();
        }

        ArrayList<String> paths = new ArrayList<>();
        for (int step = 1; step <= 3; step++) {
            for (String path : getStairPaths(n - step)) {
                paths.add(step + path);
            }
        }
        return paths;
    }
}
