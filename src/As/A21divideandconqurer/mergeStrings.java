package As.A21divideandconqurer;

public class mergeStrings {

    public static String[]  string(String[] astr , int si , int ei){
        if (si==ei){ // si>=ei
            return astr ;
        }

        int mid = si + (ei -si )/2 ;
        string(astr , si , mid );
//        System.out.println(mid);
        astr = mergestr(astr,si,mid);
//        string(astr , mid+1 , ei );

        return astr ; //
    }

    public static String[] mergestr(String[] astr , int si , int mid){  // ei
        String[] nstr = new String[astr.length] ;
        int i = 0 ;



        return nstr ;
    }

    public static void main(String[] args) {
        String str[] = {"sun","earth","mars","mercury","agag"};
//        System.out.println(str.length-1);
        String[] sstr  = string(str,0,str.length-1);
//         string(str,0,str.length-1);

        for (int i = 0 ; i < sstr.length ; i++){
            System.out.print(sstr[i]+" ");
        }

    }
}











//        if (mid == si){
//            if(astr[si].charAt(i) < astr[mid].charAt(i)) {    //(mid==si){
////                String temp = astr[si] ;
////                astr[si] = astr[mid+1] ;
////                astr[mid+1] = temp ;
//
//            }
//        }








//public static void strmrg(String[] str , int si , int ei ) {
//        if (si >= ei ){
//            return ;
//        }
//
//        int mid = si + (ei-si)/2 ;
//        strmrg(str,si,mid);
//        strmrg(str,mid+1,ei);
//        stradd(str,si,mid,ei);
//
//    }
//
//    public static void stradd(String[] str , int si , int mid , int ei){
//        String merger[] = new String[ei-si+1] ;
//        int indx1 = si ;
//        int indx2 = mid+1 ;
//        int x = 0 ;
//
//        while (indx1  <= mid && indx2 <= ei){
//            if (str[indx1].charAt(0) <= str[indx2].charAt(0)){
//                merger[x++] = str[indx1++] ;
//            }else {
//                merger[x++] = str[indx2++] ;
//            }
//        }
//
//        while (indx1 <= mid){
//            merger[x++] = str[indx1++] ;
//        }
//        while (indx2 <= ei){
//            merger[x++] = str[indx2++];
//        }
//
//        for (int i = 0 , j = si ; i < merger.length ;  i++,j++){
//            str[j] = merger[i];
//        }
//    }

