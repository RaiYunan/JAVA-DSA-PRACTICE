package StringPrograms;

public class LC2129_CapitalizeTheTitle {

    // O(n) time | O(n) space
    static String capitalizeTitle(String title) {
        StringBuilder ans = new StringBuilder();
        for (String word : title.split(" ")) {
            word = word.toLowerCase();
            if (word.length() >= 3) word = Character.toUpperCase(word.charAt(0)) + word.substring(1);
            ans.append(word).append(" ");
        }
        return ans.toString().trim();
    }

    void main() {
        System.out.println(capitalizeTitle("capiTalIze tHe titLe")); // Capitalize The Title
        System.out.println(capitalizeTitle("First leTTeR of EACH Word")); // First Letter of Each Word
        System.out.println(capitalizeTitle("i lOve leetcode"));       // i Love Leetcode
    }
}