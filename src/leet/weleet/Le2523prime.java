package leet.weleet;

import java.util.Arrays;
import java.util.HashSet;
import java.util.TreeSet;

public class Le2523prime {

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int[] closestPrimes(int left, int right) {

        int ans[] = {-1, -1};

        int i = 0;
        if (left % 2 == 0) {

            i = left + 1;
            if (left == 2 ){
                i = left ;
            }
        } else {

            i = left;
            if (i == 1 ){
                i = left+1;
            }
        }

 
        TreeSet<Integer> hs = new TreeSet<>();
        for (int j = i; j <= right; j++) {
            System.out.println(j);
            if (isPrime(j)) {
                hs.add(j);
            }
        }
        System.out.println(hs);

        if (hs.size() ==1)return ans;
        int min = right;
        Integer a = right;
        for (Integer k : hs) {
            System.out.println(k-a+" "+ a + " "+ k);
            int temp = k - a;
            if (min > temp && temp >= 0) {
                min = temp;
                ans[0] = a;
                ans[1] = k;
            }
            a = k;

        }

        return ans;
    }

    public static void main(String[] args) {

        int left = 1, right = 2;
        System.out.println(Arrays.toString(closestPrimes(left, right)));
    }
}
