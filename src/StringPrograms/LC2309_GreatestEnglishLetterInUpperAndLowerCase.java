package StringPrograms;

public class LC2309_GreatestEnglishLetterInUpperAndLowerCase {

    // O(n) time | O(1) space
    static String greatestLetter(String s) {
        boolean[] lower = new boolean[26];
        boolean[] upper = new boolean[26];
        for (char ch : s.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') lower[ch - 'a'] = true;
            else                        upper[ch - 'A'] = true;
        }
        for (int i = 25; i >= 0; i--)
            if (lower[i] && upper[i]) return String.valueOf((char) ('A' + i));
        return "";
    }

    void main() {
        System.out.println(greatestLetter("lEeTcOdE"));  // E
        System.out.println(greatestLetter("arRAzFif"));  // R
        System.out.println(greatestLetter("AbCdEfGhIjK")); // ""
    }
}