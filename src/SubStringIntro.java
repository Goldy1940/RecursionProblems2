/*
 * Practice: the two forms of String.substring - from an index, and between two
 * indices.
 * Correct as written; only formatting and naming were tidied.
 */
public class SubStringIntro {
    public static void main(String[] args) {
        String name = "PowerRangers";
        int len = name.length();

        String fromIndex = name.substring(4);
        String between = name.substring(2, len);

        System.out.println(fromIndex);
        System.out.println(between);
    }
}
