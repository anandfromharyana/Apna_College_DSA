package Le.wedone.L19OOPs;

public class Overloading {
    public static void main(String[] args) {
        sum x = new sum();
        int a = 10 ;
        int b = 3 ;
        System.out.println(x.sum(a,b,b));


    }
}


class sum{
    int sum(int a , int b ){
        return a+b ;
    }int sum(int a , int b ,int c){
        return a+b+c;
    }
}