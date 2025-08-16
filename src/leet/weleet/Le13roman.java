package leet.weleet;

public class Le13roman {

    public static int  romanToInt(String s) {
        int sum = 0 ;

        for (int i = 0 ; !s.isEmpty() ; i++){
            String temp = s.charAt(i) +""+ s.charAt(i+1) ;
            if (temp.equals("IV") ){
                sum = sum+ 4 ;
            } else if (temp.equals("IX")) {
                sum = sum + 9 ;
            } else if (temp.equals("XL")) {
                sum = sum + 40 ;
            }else if (temp.equals("CL")) {
                sum = sum + 90 ;
            }else if (temp.equals("DL")) {
                sum = sum + 400 ;
            }else if (temp.equals("ML")) {
                sum = sum + 900 ;
            }else {

            }





        }


        return 0 ;
    }
    public static void main(String[] args) {
        String str = "MCMXCIV" ;
        int ans = romanToInt(str);

        System.out.println(ans);

    }
}
