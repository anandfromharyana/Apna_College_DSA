package leet.weleet;

public class Le2579pixel   {

    public static long coloredCells(int n) {

        long base = 1 ;
        long add = 4 ;

        for (int i = 1 ; i < n ;i++){
            base = base + add*i;

        }

        return base ;
    }
    public static void main(String[] args) {
        System.out.println(coloredCells(3));
    }
}
