package StringPrograms;

public class LC1844_ReplaceAllDigitsWithCharacters {

    //  O(n) time | O(n) space
    static String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            arr[i] = (char) (arr[i] + arr[i] - '0');
        }

        return new String(arr);
    }

    void main() {
        System.out.println(replaceDigits("a1c1e1")); // abcdef
        System.out.println(replaceDigits("a1b2c3d4e")); // abbdcfdhe
    }
}
