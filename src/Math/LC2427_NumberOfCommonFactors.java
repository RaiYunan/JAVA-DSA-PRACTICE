package Math;

public class LC2427_NumberOfCommonFactors {
    // O(log(min(a,b)) + sqrt(gcd)) time | O(1) space
    static int commonFactors(int a, int b) {
        int gcd = findGCD(a, b);
        int count = 0;

        for (int i = 1; i * i <= gcd; i++) {
            if (gcd % i == 0) {
                count++;

                if (i != gcd / i) {
                    count++;
                }
            }
        }
        return count;
    }

    static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    void main() {
        System.out.println(commonFactors(12, 36));
        System.out.println(commonFactors(25, 30));
    }
}
