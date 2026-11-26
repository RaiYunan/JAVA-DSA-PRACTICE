package Math;

public class LC1979_FIndGreatestCommonDivisiorOfArray {

    //iterative euclid - O(n + log(max)) time | O(1) space
    static int findGCDIterative(int[] nums){
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;

        for(int num:nums){
            min=Math.min(min,num);
            max=Math.max(max,num);
        }

        while(max!=0){
            int temp=max;
            max=min%max;
            min=temp;
        }
        return min;
    }

    //recursive euclid - O(n + log(max)) time | O(log(max)) space
    static int findGCD(int[] nums){
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;

        for(int num:nums){
            min=Math.min(min,num);
            max=Math.max(max,num);
        }

        return gcd(min,max);
    }

    static int gcd(int a,int b){
        return b==0?a:gcd(b,a%b);
    }
    void main(){
        int[] a={2, 5, 6, 9, 10};
        int[] b={7, 5, 6, 8, 3};
        int[] c={3, 3};

        System.out.println(findGCDIterative(a));
        System.out.println(findGCDIterative(b));
        System.out.println(findGCDIterative(c));

        System.out.println(findGCD(a));
        System.out.println(findGCD(b));
        System.out.println(findGCD(c));
    }
}
