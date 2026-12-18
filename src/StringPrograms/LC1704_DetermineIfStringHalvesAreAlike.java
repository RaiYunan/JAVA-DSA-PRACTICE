package StringPrograms;

public class LC1704_DetermineIfStringHalvesAreAlike {

    // O(n) time | O(1) space
    static boolean halvesAreAlike(String s) {
        int mid = s.length() / 2, count = 0;
        String vowels = "aeiouAEIOU";
        for (int i = 0; i < mid; i++) {
            if (vowels.indexOf(s.charAt(i))       != -1) count++;
            if (vowels.indexOf(s.charAt(i + mid)) != -1) count--;
        }
        return count == 0;
    }

    void main() {
        System.out.println(halvesAreAlike("book"));       // true
        System.out.println(halvesAreAlike("textbook"));   // false
        System.out.println(halvesAreAlike("AbCdEfGh"));   // true
    }
}