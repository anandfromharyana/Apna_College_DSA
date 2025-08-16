package Le.wedone.L15Sorting;

public class bubblesort {
    public static void sorting(int sort[]){ // Integer
        // acending order
        int limi = sort.length ;
        int l = sort.length -1 ;

        for (int i = 0 ; i <= l ; i ++ ){


            for (int j = 1 ; j <= limi - i  ; j++ ) {
                if (i == 0)
                {
                   continue;
                }

                if (sort[j - 1] < sort[j]) {     // > for decending
                    int temp = sort[j - 1];
                    sort[j - 1] = sort[j];
                    sort[j] = temp;

                }
            }

        }

        for (int i = 0 ; i <= sort.length-1 ; i++){
            System.out.println(sort[i]);
        }

    }

    public static void main(String[] args) {

        int unsort [] = {5,2,3,3,4 , 2,1}; //Integer
        sorting(unsort);

    }
}
