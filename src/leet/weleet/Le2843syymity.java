package leet.weleet;

public class Le2843syymity {

    public int countSymmetricIntegers(int low, int high) {


        int ans = 0 ;
        for (int i = low; i <= high ; i++) {
            if (i >= 10 && i <=99){
                if (i%11==0){
                    ans++;
                }
            } else if (i >= 1000 && i < 10000) {
                int temp = i ;

                int d = temp % 10 ;
                temp = temp/10 ;

                int c = temp % 10 ;
                temp = temp/10 ;

                int b = temp % 10 ;
                temp = temp/10 ;

                int a = temp % 10 ;

                if (a +b == c +d ){
                    ans++;
                }


            }

        }

        return ans ;
    }

    public static void main(String[] args) {

    }
}
