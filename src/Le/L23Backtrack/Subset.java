package Le.L23Backtrack;

public class Subset {
    public static void sbst (String str , int i , String ans){
        if (i == str.length()){
            if (ans.length() == 0 ){
                System.out.println("Null");
            }else {
                System.out.println(ans);
            }
            return;
        }

        sbst(str,i+1 , ans+str.charAt(i));
        sbst(str,i+1 , ans);

    }


    public static void prinstring(String str){
        System.out.println(str);
    }


    public static void main(String[] args) {
        String str = "abc" ;
        sbst(str,0,"");

    }
}



//          a b c
//
//
//                c
//
//                b
//                        b c
//                                a b c
//                a b
//                        a c
//                                a
