package StringPrograms;

public class LC2186_MinimumNumberOfStepsToMakeTwoStringsAnagramII {

    // O(n + m) time | O(1) space
    static int minStepsTwoArrays(String s, String t) {
        int[] a = new int[26], b = new int[26];
        for (char c : s.toCharArray()) a[c - 'a']++;
        for (char c : t.toCharArray()) b[c - 'a']++;
        int ans = 0;
        for (int i = 0; i < 26; i++) ans += Math.abs(a[i] - b[i]);
        return ans;
    }

    // optimal - single array, O(n + m) time | O(1) space
    static int minSteps(String s, String t) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) freq[c - 'a']++;
        for (char c : t.toCharArray()) freq[c - 'a']--;
        int ans = 0;
        for (int count : freq) ans += Math.abs(count);
        return ans;
    }

    void main() {
        System.out.println(minStepsTwoArrays("leetcode", "coats")); // 7
        System.out.println(minStepsTwoArrays("night", "thing"));    // 0

        System.out.println(minSteps("leetcode", "coats"));          // 7
        System.out.println(minSteps("night", "thing"));             // 0
    }
}