/*
 * Practice: print every permutation of a string (pick one character, recurse on
 * the rest).
 * Correct as written; only formatting and naming were tidied.
 */
public class Permutations {
    public static void main(String[] args) {
        String str = "abc";
        printPermutations(str, "");
    }

    static void printPermutations(String ques, String asf) {
        if (ques.length() == 0) {
            System.out.println(asf);
            return;
        }
        for (int i = 0; i < ques.length(); i++) {
            char ch = ques.charAt(i);
            String leftPart = ques.substring(0, i);
            String rightPart = ques.substring(i + 1);
            printPermutations(leftPart + rightPart, asf + ch);
        }
    }
}
