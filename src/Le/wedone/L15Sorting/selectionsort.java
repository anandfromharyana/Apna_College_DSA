package Le.wedone.L15Sorting;

public class selectionsort {

    public static void selection(int sort[]){

        int l = sort.length-1 ;

        int select[] = new int[l+1] ;

        // acending
        // smallest in the array

        // by creating array
        // if we dont want to create the ne array then swap the arrays position 

        for(int i = 0 ; i <= l ; i++){

            int smid = 0 ;  // small index
            int small = Integer.MAX_VALUE ;

            for (int j = 0 ; j <= l ; j++) {

                if ( sort[j] <= small ){
                    small = sort[j];
                    smid = j ;
                }

                //   small = Integer.min(small , sort[j]);

            }
            select[i] = small ;
            sort[smid] = Integer.MAX_VALUE ;
        }

        System.out.print("[");

        for (int i = 0 ; i <= l ; i++){
            System.out.print(select[i]);
            if (i!=l){
                System.out.print(",");
            }
        }

        System.out.print("]");

    }

    public static void main(String[] args) {
        int sort[] = {5,4,1,3,2};

        selection(sort);
    }
}
