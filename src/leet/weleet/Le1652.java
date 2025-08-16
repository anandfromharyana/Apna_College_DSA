package leet.weleet;

public class Le1652 {
    public static int[] decrypt(int[] code, int k) {
        int n = code.length;
        int [] ans = new int[n];

        for(int i = 0 ; i <n ; i++){
            int sum = 0 ;

            if(k != 0){
                if(k>0){
                    int cou = k ;
                    int j = 1 ;
                    while( cou != 0 ){
                        sum  = sum + code[i+j];
                        j++;
                        if((i+j) == n ){
                            j = 0 ;
                        }
                        cou--;

                    }
                }
            }
        }


        return ans;

    }


    public static void main(String[] args) {
          int code[] = {5, 7, 1, 4};
          int k = 3 ;
        System.out.println(decrypt(code,k));

    }
}
