package As.Assi12;

public class Sumofdigits {
    public static  int sum(int digit){

        int sum = 0 ;

        for (int i = 0 ; digit >0 ; i++){

            int rem = digit % 10 ;

            sum = sum + rem ;
             digit = digit / 10 ;


        }

        return sum ;
    }

    public static void main(String[] args) {
        int digi = 46542020 ;
        int sum = sum(digi);
        System.out.println(sum);
    }

}
