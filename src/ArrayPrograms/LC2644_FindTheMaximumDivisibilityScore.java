package ArrayPrograms;

public class LC2644_FindTheMaximumDivisibilityScore {

    // brute force | O(n*m) time | O(1) space
    static int maxDivScore(int[] nums, int[] divisors) {
        int bestDivisor = divisors[0], bestScore = -1;
        for (int d : divisors) {
            int score = 0;
            for (int num : nums) if (num % d == 0) score++;
            if (score > bestScore || (score == bestScore && d < bestDivisor)) {
                bestDivisor = d;
                bestScore = score;
            }
        }
        return bestDivisor;
    }

    void main() {
        System.out.println(maxDivScore(new int[]{2, 9, 15, 50}, new int[]{5, 3, 7, 2})); // 2
        System.out.println(maxDivScore(new int[]{4, 7, 9, 3, 9}, new int[]{5, 2, 3}));   // 3
        System.out.println(maxDivScore(new int[]{20, 14, 21, 10}, new int[]{10, 16, 20})); // 10
    }
}