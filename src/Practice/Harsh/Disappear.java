package Practice.Harsh;
// print the missing numbers in the sorted array
public class Disappear {

    public static void missing(int  arry[]){
       int d =  arry[1] - arry[0] ;
        for (int i = 0 ; i < arry.length-1;i++){

            if (arry[i+1] - arry[i] != d ){
                System.out.println(arry[i] + 1 );
            }

        }

    }


    public static void main(String[] args) {
        // let x and y are zero
//        int x = 0 ;
//        int y = 0 ;
//        int sorted [] = {0,1,2,3,4,5,6,x,y};
         int sorted [] = {0,1,2,4,5,7};


        missing(sorted);



    }

}
////            if(arry[i+1] - arry[i] == d){
////                System.out.println("hi");
////            }
//            if (arry[i] == x){
//                System.out.println(i);
