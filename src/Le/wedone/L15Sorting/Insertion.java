package Le.wedone.L15Sorting;
// inserting the element in the array at in suitable position

public class Insertion {

    public static void sorting(int insert[]){

        int l = insert.length -1 ;

        for (int i = 1 ; i <=l ; i++){
            int curr = insert[i] ;
            int prev = i -1 ;

            // finding out the correct position
            while (prev >= 0 && insert[prev] > curr){
                insert[prev+1] = insert[prev] ;
                prev--;
            }
            // insertion
            insert[prev+1] = curr ;
        }

        for (int i = 0 ; i <=l ; i++){
            System.out.print(insert[i] );
            if (i!=l){
                System.out.print(",");
            }
        }
        System.out.print("]");


    }

    public static void main(String[] args) {
        int insert[]  = {5,4,-1,-3,2};
        sorting(insert);


    }
}

//
//     like a bubble sort
//     ascending order
//
//
//    int l = insert.length-1 ;
//
//        for (int i = 0 ; i <= l ; i++){
//
//                for (int j = 1 ; j <=l ; j++){
//
//                if (insert[j-1] > insert[j] ){
//                int temp = insert[j-1];
//                insert[j-1] = insert[j] ;
//                insert[j] = temp ;
//
//                }
//
//                }
//
//                }
//                System.out.print("[");

