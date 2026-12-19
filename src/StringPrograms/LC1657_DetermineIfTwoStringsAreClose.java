package StringPrograms;

import java.util.Arrays;

public class LC1657_DetermineIfTwoStringsAreClose {

    //O(n) time | O(1) space
    static boolean closeStrings(String word1, String word2) {
        if (word1.length() != word2.length()) return false;
        int[] freq1 = new int[26], freq2 = new int[26];
        for (char ch : word1.toCharArray()) freq1[ch - 'a']++;
        for (char ch : word2.toCharArray()) freq2[ch - 'a']++;
        for (int i = 0; i < 26; i++)
            if ((freq1[i] == 0) != (freq2[i] == 0)) return false;
        Arrays.sort(freq1);
        Arrays.sort(freq2);
        return Arrays.equals(freq1, freq2);
    }

    void main() {
        System.out.println(closeStrings("abc", "bca"));       // true
        System.out.println(closeStrings("a", "aa"));          // false
        System.out.println(closeStrings("cabbba", "abbccc")); // true
    }
}