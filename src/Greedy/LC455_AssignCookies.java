package Greedy;

import java.util.Arrays;

public class LC455_AssignCookies {

    // O(n log n + m log m) time | O(1) space
    static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i = 0, j = 0;
        while (i < g.length && j < s.length) {
            if (s[j] >= g[i]) i++;
            j++;
        }
        return i;
    }

    void main() {
        System.out.println(findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}));    // 1
        System.out.println(findContentChildren(new int[]{1, 2}, new int[]{1, 2, 3}));    // 2
        System.out.println(findContentChildren(new int[]{10, 9, 8, 7}, new int[]{5, 6, 7, 8})); // 2
    }
}