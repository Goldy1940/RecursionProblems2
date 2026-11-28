/*
 * Practice: bubble sort by recursion (r = last unsorted index, c = current index).
 * Fixed: the swap was arr[c+1] = arr[c]; arr[c] = temp;, which copies arr[c] into
 * both slots and left the array as [4, 4, 4, 4]. It is now a real swap.
 */
import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 1};
        bubble(arr, arr.length - 1, 0);
        System.out.println(Arrays.toString(arr));
    }

    static void bubble(int[] arr, int r, int c) {
        if (r == 0) {
            return;
        }
        if (r > c) {
            if (arr[c] > arr[c + 1]) {
                int temp = arr[c];
                arr[c] = arr[c + 1];
                arr[c + 1] = temp;
            }
            bubble(arr, r, c + 1);
        } else {
            bubble(arr, r - 1, 0);
        }
    }
}
