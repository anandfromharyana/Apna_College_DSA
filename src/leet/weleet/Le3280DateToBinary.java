package leet.weleet;
import java.util.*;

public class Le3280DateToBinary {
    public static String convertDateToBinary(String date) {
        String str ="";
        
        String ytr = date.substring(0,4);
        String mtr = date.substring(5,7);
        String dtr = date.substring(8,10);

        int y = Integer.parseInt(ytr);
        int m = Integer.parseInt(mtr);
        int d = Integer.parseInt(dtr);


        str =  Integer.toBinaryString(y) + "-" + Integer.toBinaryString(m) + "-" + Integer.toBinaryString(d);

        return str;
    }


    public static void main(String[] args) {
           String str = "2080-02-29" ;
        System.out.println(convertDateToBinary(str));
    }
}
