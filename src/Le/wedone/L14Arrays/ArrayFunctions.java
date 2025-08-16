package Le.wedone.L14Arrays;

public class ArrayFunctions {
    public static void update(int mm[] , int d ){
        d = 5 ;

        for (int i = 0 ; i < mm.length; i++){     // remember out of bound
        mm[i] = mm[i]+1 ;

        }

    }

    public static void main(String[] args) {
        int Aray[] = { 1,4,5,5,5} ;
        int d = 10 ;
        update(Aray ,d);

// print all data
        for (int i = 0 ; i < Aray.length ;i++){
            System.out.print(Aray[i]  +" " + d );

        }

        System.out.println();
    }
}







// trying to give input
//  Scanner nn = new Scanner(System.in);

//        for (int i = 0 ; i <= arr.length ; i++){
//            arr[i] = nn.nextInt(i);
//            System.out.println(arr[i]);  }
