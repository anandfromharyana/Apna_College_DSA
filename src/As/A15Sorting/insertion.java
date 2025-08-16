package As.A15Sorting;
// [3, 6, 2, 1, 8, 7, 4, 5, 3, 1}    in descending order
public class insertion {
    public static void main(String[] args) {
        int insert[] = { 3, 6, 2, 1, 8, 7, 4, 5, 3, 1};

        for (int i = 0 ; i <= insert.length-1 ; i++){
            for (int j = i ; j >0 ; j-- ){

                if (insert[j-1] < insert[j]){
                    int temp = insert[j-1] ;
                    insert[j-1] = insert[j];
                    insert[j] = temp ;
                }
            }

        }

        for (int i = 0 ; i <= insert.length-1 ; i++ ){
            System.out.print(insert[i]);
        }

    }
}













// 8797060604  fucking caller