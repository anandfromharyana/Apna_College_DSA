package Le.L29Greedy;

import java.util.Arrays;

public class absloutepairmin {
    public static void main(String[] args) {
        int a[] = {4,1,8,7};
        int b[] = {2,3,6,5};

        int sum = 0 ;

        Arrays.sort(a);
        Arrays.sort(b);

        for (int i = 0 ; i <a.length ; i++ ){
            int temp =  a[i] - b[i];

//           temp =  Math.abs(temp);

            if (temp < 0 ){
                temp =  -temp  ;
            }

            sum = sum+temp ;
        }

        System.out.println(sum);

    }
}
