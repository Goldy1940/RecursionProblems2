/*
 * Practice: first index of a target in an array, by recursion.
 * Fixed: main searched for 10, which is not in the array, so the only possible
 * output was -1 and the code looked broken when it was not. It now searches for
 * a value that is actually there.
 */
public class FirstIndex {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 5, 6, 3, 4, 57, 8};
        System.out.println(first(arr, 5, 0));
        System.out.println(first(arr, 10, 0));
    }

    static int first(int[] arr, int target, int n) {
        if (arr.length == n) {
            return -1;
        }
        if (arr[n] == target) {
            return n;
        }
        return first(arr, target, n + 1);
    }
}
