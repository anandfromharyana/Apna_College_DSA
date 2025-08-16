package Le.wedone.Lect12;

//  call by value


public class Swap {
    public  static  void swap(int a , int b){

        int temp = a ;
        a = b ;
        b = temp;

                 System.out.println(a);
//        return  ;

    }

    public static void main(String[] args) {
        int x = 4 ;
        int y = 5 ;
        swap(x,y);

        System.out.println(y);



    }
}
