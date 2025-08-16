package Le.wedone.Lect11;

//   with or without ascaii value

public class CharPattarans {
    public static void main(String[] args) {

        char ch = 'A';
        int c = 7 ;

        for (int i = 1 ; i <=c ; i ++ ){
            for (int j = 1 ; j <=i ; j++ ){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}

//        char A = 65;
//
//
//
//        for (char i = 65  ; i <=74 ; i++) {
//            for ( char j = 65 ; j <= i ; j++){
//
//                System.out.print(j);
//            j++;
//        }
//
//             }
//            System.out.println();
//        }
//    }

