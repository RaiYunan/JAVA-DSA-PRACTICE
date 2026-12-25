package BitManipulation;

public class LC1017_ConvertToBaseNeg2 {
    //repeated division by -2, O(log n) time | O(log n) space
    static String baseNeg2(int n) {
        if (n == 0) return "0";

        StringBuilder sb = new StringBuilder();

        while (n != 0) {
            int rem = n % -2;
            n /= -2;

            if (rem < 0) {
                rem += 2;
                n++;
            }

            sb.append(rem);
        }
        return sb.reverse().toString();
    }

    void main() {
        System.out.println(baseNeg2(2));
        System.out.println(baseNeg2(3));
        System.out.println(baseNeg2(4));
    }
}
