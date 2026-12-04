package StringPrograms;

public class LC2678_NumberOfSeniorCitizens {

    // O(n) time | O(1) space
    static int countSeniors(String[] details) {
        int count = 0;
        for (String s : details) {
            int age = (s.charAt(11) - '0') * 10 + (s.charAt(12) - '0');
            if (age > 60) count++;
        }
        return count;
    }

    void main() {
        System.out.println(countSeniors(new String[]{"7868190130M7522", "5303914400F9211", "9273338290F4010"})); // 2
        System.out.println(countSeniors(new String[]{"1313579440F2036", "2921522980M5644"}));                  // 0
    }
}
