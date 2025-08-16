package Le.L36hashing;

import java.util.HashSet;

public class distnictelements {
    public static void main(String[] args) {
        int arr[] = {2,3,4,2,4,6,4,5,7,8};
        HashSet<Integer> hm = new HashSet<>();
        for (int i = 0; i < arr.length  ; i++) {
            hm.add(arr[i]);
        }
        System.out.println(hm);
    }
}
