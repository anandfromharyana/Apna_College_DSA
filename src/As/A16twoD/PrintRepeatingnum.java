package As.A16twoD;
// Print the number of 7’s that are inthe 2d array.Example :Input - int[][] array = { {4,7,8},{8,8,7} };Output - 2

public class PrintRepeatingnum {

//    public static int[][] matrixcr(){
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter the rows : ");
//        int r =  sc.nextInt();
//        System.out.print("enter the columns : ");
//        int c =  sc.nextInt();
//        int matrix[][] = new int[r-1][c-1];
//
//        int num = 0 ;
//
//        for (int i = 0 ; i <r ; i++){
//
//            for (int j = 0 ; j <c ; c++){
//                matrix[i][j] = num;
//                num++;
//            }
//        }
//
//        return matrix ;
//    }

    public static void main(String[] args) {
        int [][] nums = { {4,7,8},
                          {8,8,7} } ;
        int key = 7 ;
        int count = 0 ;

        for (int i = 0 ; i <nums.length; i++ ){
            for (int j = 0 ; j < nums[0].length ; j++){
                if (nums[i][j] == key ){
                    count++;
                }
            }
        }
        System.out.println(count);

    }
}
