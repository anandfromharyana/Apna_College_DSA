package leet.weleet;

public class Le1684 {


    public static int countConsistentStrings(String allowed, String[] words) {
        int count = 0 ;

//        char ch[] = new char[allowed.length()];
//
//        for (int i = 0 ; i < ch.length ; i++){
//            ch[i] = allowed.charAt(i) ;
//        }


        for (int w = 0 ; w < words.length ; w++){


//            // words[w]. array of char
//            char[] th = new char[words[w]..length()];
//            for (int c= 0 ; c < words[w]..length();c++){
//                th[c] = words[w]..charAt(c) ;
//            }


            int wount  = 0 ;
            System.out.println(words[w]);

            int tount = 0 ;
            for (int t = 0 ; t < words[w].length() ; t++){


                for (int a = 0 ; a < allowed.length()  ; a++){

                    if (words[w].charAt(t) !=  allowed.charAt(a)){
                        System.out.print(words[w].charAt(t) +"=" +allowed.charAt(a) );
                        tount++;
                        System.out.print(tount);
                    }else{
                        wount++ ;
//                        System.out.print (" *"+wount +" ");
                    }
                }
                System.out.println();

            }
            System.out.println();
            if (wount == words[w].length()){
                count++;
            }

        }
        return  count ;

    }

    public  static String toLowerCase(String s) {

        String str = new String( );

        for (int i = 0 ; i < s.length() ; i++){

            char c = s.charAt(i);
            int x = (int) c ;

            if (x <= 90  && x >=64){
                x = x + 32 ;
            }

            char y = (char) x ;

            str = str+y ;

        }

        return str ;
    }

    public static char nextGreatestLetter(char[] letters, char target) {
        char ch = letters[0];
        for(int i = 0 ; i < letters.length ; i++){

            if((int) target < (int) letters[i]){
                ch = letters[i];
                System.out.print(ch+"--");
                break;
            }

        }
        System.out.println();

        return ch ;

    }

        public static void main(String[] args) {
        char c[] = { 'c','f','j'} ;

        char ch = 'a';
            System.out.println(nextGreatestLetter(c,ch));

//          String  allowed = "Abs" ;
//            System.out.println(toLowerCase(allowed));

        }
}
////          String  words[] = {"ad","bd","aaab","baa","badab"};
//          String  words[] = {"a","b","c","ab","ac","bc","abc"};
//            System.out.println(countConsistentStrings(allowed,words));




//
//        for(int i = 0 ; i < words.length ; i++){
//
//        for(int j = 0 ; j < words[i].length() ; j++){
//
//int h = 0 ;
//                for(int k = 0 ; k < allowed.length() ; k++){
//        if (allowed.charAt(k) != words[i].charAt(j)){
//j = words[i].length();
//                   }else {
//count++;
//        }
//        }
//
//        }
//
//        }