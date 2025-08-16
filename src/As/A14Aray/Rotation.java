package As.A14Aray;
import  java.util.Random;

public class Rotation {

    public static void rotation(int array[] , int tar){


        int n = array.length;
        Random random = new Random();
        int r = random.nextInt(0,n);

        System.out.print("The Given array : ");
        for(int i = 0 ; i <= array.length-1 ; i++){
            System.out.print(array[i] );
            if(i!= array.length -1 ){
                System.out.print(",");
            }
        }
        System.out.println();

        int naya[] = new int[array.length];
        int x = 0 ;

        System.out.println("Povit index : " + r);
        System.out.print("The array after the opration of  povit index : ");

        for (int i = r ; i<=array.length-1 ; i++){
           // System.out.print(array[i]);
            naya[x] = array[i] ;
            x++;
         //   if (i != array.length-1){
           //     System.out.print(",");
           // }
        }
        for (int i = 0 ; i < r ; i++){
          //  System.out.print(","+array[i]);
            naya[x] = array[i];
            x++;
        }

        for (int i = 0 ; i <= naya.length-1 ; i++){
            System.out.print(naya[i]);
            if (i != naya.length-1){
                System.out.print(",");
            }
        }
        System.out.println();
        System.out.println("Here we have to find the target which is "+ tar);

        int o = 0 ;

        for (int i = 0 ; i<= naya.length-1 ; i++){
            if (naya[i] == tar){
                o = i;
                break;
            }else {
                o = -1 ;
            }
        }
        System.out.println("Index of target : " + o);
  //  }
}

    public static void main(String[] args) {
        int num[] = {0,1,2,4,5,6,7} ;
        int target = 0;

       // target = 8 ;

//        int num[] = { 1 ,2} ;
//         int num[] = {1};
//        int target = 1 ;

         rotation(num,target);


    }
}



//        int n = num.length  ;
//        Random random = new Random();
//        int r = random.nextInt(0,3);
//        System.out.println(r);

// if random integer have a start from 1
//
//        if (array.length == 1){
//            System.out.println("The new array : " + array[0]);
//
//            if (tar == array[0]){
//                System.out.println("Output : 0 ");
//            }else {
//                System.out.println("Output : -1");
//            }
//
//        } else if (array.length==2) {
//            int n = array.length  ;
//            Random random = new Random();
//            int r = random.nextInt(0,2);
//
//        } else {
