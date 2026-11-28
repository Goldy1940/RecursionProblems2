/*
 * Practice: print every subsequence of a string, by recursion.
 * Fixed: the Scanner was never closed. It now uses try-with-resources and reads
 * a whole line instead of a single token, so spaces in the input are kept.
 */
import java.util.ArrayList;
import java.util.Scanner;

public class GetSubSequence {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the string :");
            String str = sc.nextLine();
            ArrayList<String> result = gss(str);
            System.out.println(result);
        }
    }

    public static ArrayList<String> gss(String str) {
        if (str.length() == 0) {
            ArrayList<String> bres = new ArrayList<>();
            bres.add("");
            return bres;
        }
        char ch = str.charAt(0);
        String rest = str.substring(1);
        ArrayList<String> rress = gss(rest);

        ArrayList<String> mres = new ArrayList<>();
        for (String rstr : rress) {
            mres.add(rstr);       // without the first character
            mres.add(ch + rstr);  // with the first character
        }
        return mres;
    }
}
