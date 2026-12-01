package StringPrograms;

public class LC2124_CheckIfAllAsAppearBeforeAllBs {

    // O(n) time | O(1) space
    static boolean checkString(String s) {
        boolean seenB = false;
        for (char c : s.toCharArray()) {
            if (c == 'b') seenB = true;
            else if (seenB) return false;
        }
        return true;
    }

    void main() {
        System.out.println(checkString("aaabbb")); // true
        System.out.println(checkString("abab"));   // false
        System.out.println(checkString("bbb"));    // true
    }
}
