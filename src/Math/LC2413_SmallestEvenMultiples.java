package Math;

public class LC2413_SmallestEvenMultiples {
    // math - O(1) time | O(1) space
    static int smallestEvenMultiple(int n){
        if(n%2==0) return n;
        return n*2;
    }

    // lcm formula - lcm(2, n) = 2n / gcd(2, n) | O(log n) time | O(1) space
    static int smallestEvenMultipleLCM(int n){
        return (2*n)/gcd(2,n);
    }

    static int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    void main(){
        System.out.println(smallestEvenMultiple(5));    // 10
        System.out.println(smallestEvenMultiple(6));    // 6

        System.out.println(smallestEvenMultipleLCM(5)); // 10
        System.out.println(smallestEvenMultipleLCM(6)); // 6

    }
}
