/*
 * Practice: print an array from the end down to the start and back again, by
 * printing before and after the recursive call.
 * Fixed: main passed the literal 10 instead of arr.length, which would throw
 * ArrayIndexOutOfBoundsException the moment the array changed size; the method
 * declared "throws Exception" for no reason; and the base case printed arr[0] a
 * third time, so the middle element appeared three times in a row.
 */
public class PrintArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        displayArr(arr, arr.length);
    }

    static void displayArr(int[] arr, int idx) {
        if (idx == 0) {
            return;
        }
        System.out.println(arr[idx - 1]);
        displayArr(arr, idx - 1);
        System.out.println(arr[idx - 1]);
    }
}
