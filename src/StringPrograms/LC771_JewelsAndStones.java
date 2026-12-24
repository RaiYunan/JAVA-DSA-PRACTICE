package StringPrograms;

import java.util.HashSet;
import java.util.Set;

public class LC771_JewelsAndStones {

    // O(n + m) time | O(n) space
    static int numJewelsInStones(String jewels, String stones) {
        Set<Character> set = new HashSet<>();
        for (char c : jewels.toCharArray()) set.add(c);
        int count = 0;
        for (char c : stones.toCharArray()) if (set.contains(c)) count++;
        return count;
    }

    void main() {
        System.out.println(numJewelsInStones("aA", "aAAbbbb")); // 3
        System.out.println(numJewelsInStones("z", "ZZ"));       // 0
    }
}