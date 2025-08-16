package As.A20recursion;

public class Length     {

    public static int lengthh(String str , String strt , int l){
        if (str != strt){

            strt = str+str.charAt(l) ;
        }
        if (strt == str){
            return l;
        }
        return lengthh(str,strt,l+1);
    }

    public static void main(String[] args) {
        String str = "AnandVerma" ;
//        System.out.println(str.length());
//        System.out.println(lengthh(str,"" ,0));

        System.out.println(        str.substring(0,5));


    }

}
