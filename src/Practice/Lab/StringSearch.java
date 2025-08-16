package Practice.Lab;

public class StringSearch {

    public static void Search(String str , String sea){

        str = str.toUpperCase();
        sea = sea.toUpperCase();
        int lnstr = str.length() ;
        int wordln = sea.length() ;



        for (int i = 0 ; i < lnstr ; i++){
            if (sea.charAt(0) == str.charAt(i)){
                for (int j = 0 ; j < wordln ; j++){
                    if (str.charAt(i+j) == sea.charAt(j) ){
                        if (j == wordln-1 ){
                            System.out.println("The given word will start at index : " + i );
                        }
                    }
                }

            }
        }


    }

    public static void main(String[] args) {
        String str = "we have to find the word And in this string and have to print their index also";
        String search = "and" ;
         Search(str,search) ;

    }
}












//
//                            for (int k = 0 ;  k < wordln ; k ++){
//
//                                System.out.println(i+k);
//                            }
//                int j = 1 ;
//
//                while (str.charAt(i+j) == sea.charAt(j)){
//                    if (j == wordln){
//                    }
//                }
