package leet.weleet;

import java.util.Arrays;

public class Le3270key {
    public static int generateKey(int num1, int num2, int num3) {
      int ans = 0 ;

      int orr[] = new int[4];
      int srr[] = new int[4];
      int trr[] = new int[4];

      for (int i = 3 ; i >=0 ; i--){

          if (num1<10){
              orr[i] = num1;
          }
          orr[i] = num1 % 10 ;
          num1 = num1/10 ;

          if (num2<10){
              srr[i] = num2;
          }
          srr[i] = num2 % 10 ;
          num2 = num2/10 ;

          if (num3<10){
              trr[i] = num3;
          }
          trr[i] = num3 % 10 ;
          num3 = num3/10 ;

      }


      for (int i = 0 ; i < 4 ; i++){
          int x = orr[i];
          int y = srr[i];
          int z = trr[i];

          int mxy = Math.min(x,y);
          int myz = Math.min(y,z);
          int mini = Math.min(mxy,myz);
          ans = ans*10 + mini;

      }


        System.out.println(Arrays.toString(orr));
        System.out.println(Arrays.toString(srr));
        System.out.println(Arrays.toString(trr));
      return ans ;
    }
    public static void main(String[] args) {
      int num1 = 9 , num2 = 987, num3 = 879  ;
        System.out.println(generateKey(num1,num2,num3));
    }
}
