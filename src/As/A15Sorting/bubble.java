package As.A15Sorting;
// [3, 6, 2, 1, 8, 7, 4, 5, 3, 1}    in descending order
public class bubble {
    public static void main(String[] args) {
        int bubble[] = {3, 6, 2, 1, 8, 7, 4, 5, 3, 1} ;

        for (int i = 1 ; i <= bubble.length -1 ; i++){

            for (int j = 0 ; j <= bubble.length-1 ; j++ ){

                if(bubble[i] > bubble[j]){
                    int temp = bubble[i] ;
                    bubble[i] = bubble[j] ;
                    bubble[j]  = temp;

                }
            }
        }

        for (int i = 0 ; i <= bubble.length-1 ; i++){
            System.out.print(bubble[i]);
        }

    }
}
