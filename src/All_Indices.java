/*
 * Practice: return every index at which target appears in the array, by recursion.
 * Fixed: main called allIndices(array, 0, 0), passing 0 as the target, so the
 * answer was always an empty list - the array holds no zeros. The results also
 * lived in a static list, so a second call added to the first call's answer;
 * each call now builds and returns its own list.
 */
import java.util.ArrayList;

public class All_Indices {
    public static void main(String[] args) {
        int[] array = {1, 2, 1, 3, 1};
        System.out.println(allIndices(array, 1, 0));
    }

    static ArrayList<Integer> allIndices(int[] arr, int target, int ind) {
        ArrayList<Integer> ans = new ArrayList<>();
        if (ind == arr.length) {
            return ans;
        }
        if (arr[ind] == target) {
            ans.add(ind);
        }
        ans.addAll(allIndices(arr, target, ind + 1));
        return ans;
    }
}
