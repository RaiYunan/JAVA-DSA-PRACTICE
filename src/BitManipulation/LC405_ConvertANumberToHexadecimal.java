package BitManipulation;

public class LC405_ConvertANumberToHexadecimal {

    // bit masking - O(1) time | O(1) space
    static String toHex(int num){
        if(num==0) return "0";

        char[] hex="0123456789abcdef".toCharArray();
        StringBuilder sb=new StringBuilder();

        while(num!=0){
            sb.append(hex[num & 15]);
            num>>>=4;
        }
        return sb.reverse().toString();
    }
    void main(){
        System.out.println(toHex(26));  // 1a
        System.out.println(toHex(-1));  // ffffffff
        System.out.println(toHex(0));   // 0
    }
}
