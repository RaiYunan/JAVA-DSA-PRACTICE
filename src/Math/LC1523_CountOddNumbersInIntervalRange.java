package Math;

public class LC1523_CountOddNumbersInIntervalRange {

    //  O(1) time | O(1) space
    static int countOdds(int low, int high) {
        return (high + 1) / 2 - low / 2;
    }

    void main() {
        System.out.println(countOdds(3, 7));  // 3
        System.out.println(countOdds(8, 10)); // 1
        System.out.println(countOdds(4, 4));  // 0
    }
}