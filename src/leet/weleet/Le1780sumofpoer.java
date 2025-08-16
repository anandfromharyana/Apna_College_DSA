package leet.weleet;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Le1780sumofpoer {

    public static boolean checkPowersOfThree(int n) {

        ArrayList<Integer> arr = new ArrayList<>();
        HashMap<Integer, Integer> hs = new HashMap<>();

        double x = 3;
        double y = 0;
        int ans[] = new int[15];
        while (y < 15) {
            hs.put((int) y, 3);
            double temp = Math.pow(x, y);
            ans[(int) y] = (int) temp;
            y++;
        }
        System.out.println(hs);
        System.out.println(Arrays.toString(ans));


        int count = 0;
        int p = 1;

        int sum = 0;
        for (int i = 0; i <= 14; i++) {

            for (int j = 0  ; j < 14 ; j++){

                System.out.print(ans[i]+" "+ans[j]);
                System.out.println();
            } System.out.println();

            count = count + p;
            p++;

        }
        System.out.println(" Total no. of subarrays : " + count);

        System.out.println(hs);
        return false;

    }

    public static void main(String[] args) {
        System.out.println(checkPowersOfThree(21));
    }
}


////ArrayList<Integer> arrayList = new ArrayList<>();
//
//        int x = 3 ;
//        while (x <= 10000000){
//            arrayList.add(x);
//            System.out.println(x);
//            x = x*3 ;
//        }
//        HashMap<Integer,Integer> hm = new HashMap<>();
//        hm.put(0,3);
//        hm.put(1,3);
//        hm.put(2,3);
//        hm.put(3,3);
//        int l = arrayList.size();
//
//        int set[] = new int[l];
//        for (int i = 0 ; i < set.length;i++){
//            set[i] = arrayList.get(i);
//        }


//
//int count = 0 ;
//int p = 1 ;
//
//int sum = 0 ;
//        for (int i = 0; i <= l-1; i++) {
//
//        for (int j = l-1; j >= 0; j--) {
//
//        for (int k = i; k >= j; k--) {
//
//sum  = sum+set[k];
//        System.out.print("(" + set[k] + ")");
//
//                    if (k == j ){
//        System.out.print(" = "+ sum);
//                        System.out.print("  |  ");
//                    }
//                            }
//                            hs.add(sum);
//
//sum = 0 ;
//
//        }
//count = count + p;
//p++;
//        System.out.println();
//        }
//                System.out.println(" Total no. of subarrays : " + count);
//
//        System.out.println(hs);
//        if (hs.contains(n))return true ;
//        else return false;