package Le.L24arraylist;

import java.util.ArrayList;

public class PairSum2 {
//    mathaa pachi
//// sorted and rotated
public static void ckeckpair(ArrayList<Integer> arr , int target ){
    boolean let = true ;
    int sige = arr.size();
    int li = 0 ;
    int ri = sige-1 ;

    boolean till_ok = arr.get(li) > arr.get(ri);
    System.out.println(till_ok);
    int pivot = -1 ;

    for (int i = 0 ; i < sige*sige ;i++){

        if (till_ok != arr.get(li) > arr.get(ri) ){
            pivot = ri ;
            break;
        }else {
            ri--;
            li++;
        }
    }

    int lp = pivot  ;
    int rp = pivot-1 ;
    System.out.println(lp);


    while (lp!= rp){
        if (arr.get(lp)+arr.get(rp) == target){
            System.out.println(arr.get(lp)+" "+ arr.get(rp));

        }

        if (arr.get(lp)+arr.get(rp) < target){
            lp = (lp+1)%sige ;
        }else {
            rp = (sige+rp-1)%sige;
        }

    }

}

//     public static void ckeckpair(ArrayList<Integer> list , int target){
//         int bp = -1 ;
//         int n = list.size();
//         for (int i = 0 ; i < list.size() ; i++ ){
//             if (list.get(i) > list.get(i+1)){
//                 bp = i ;
//                 break;
//             }
//         }
//
//         int lp = bp+1 ;
//         int rp = bp ;
//
//         while (lp!= rp){
//
//             if (list.get(lp)+list.get(rp) == target){
//                 System.out.println(list.get(lp)+" "+list.get(rp));
//
//             }
//
//             if (list.get(lp)+list.get(rp) < target ){
//                 lp = (lp+1)% n ;
//             }
//             else {
//                 rp = (n+rp-1)%n;
//
//             }
//         }
//
//      }

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);
        arr.add(7);
        arr.add(1);
        arr.add(2);

        int target = 10 ;
        System.out.println(arr);
         ckeckpair(arr,target);



    }
}

//