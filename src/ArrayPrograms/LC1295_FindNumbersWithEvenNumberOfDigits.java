package ArrayPrograms;

public class LC1295_FindNumbersWithEvenNumberOfDigits {

    // range check - O(n) time, O(1) space
    static int findNumbers(int[] nums) {
        int count = 0;
        for (int num : nums)
            if ((num >= 10 && num <= 99) || (num >= 1000 && num <= 9999)) count++;
        return count;
    }

    // math.log10 - O(n) time | O(1) space
    static int findNumbersLog(int[] nums) {
        int count = 0;
        for (int num : nums) {
            int digits = (int) Math.log10(num) + 1;
            if (digits % 2 == 0) count++;
        }

        return count;
    }

    // brute force - O(n * d) time | O(1) space
    static int findNumbersBrute(int[] nums) {
        int count = 0;

        for (int num : nums) {
            int digits = 0;

            while (num > 0) {
                digits++;
                num /= 10;
            }

            if (digits % 2 == 0) count++;
        }

        return count;
    }

    void main() {
        int[] a = {12, 345, 2, 6, 7896};
        int[] b = {555, 901, 482, 1771};

        System.out.println(findNumbersBrute(a)); // 2
        System.out.println(findNumbersBrute(b)); // 1

        System.out.println(findNumbersLog(a));   // 2
        System.out.println(findNumbersLog(b));   // 1

        System.out.println(findNumbers(a));      // 2
        System.out.println(findNumbers(b));      // 1
    }
}
