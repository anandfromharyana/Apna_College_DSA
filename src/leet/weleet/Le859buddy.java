package leet.weleet;

public class Le859buddy {
    public boolean buddyStrings(String s, String goal) {

//
//
//        int a = -1 ;
//        int b = -1 ;
//        for (int i = 0; i < s.length(); i++) {
//
//            if (s.charAt(i) != goal.charAt(i)){
//
//                if (a == -1 ){
//                    a = i ;
//                } else if (b == -1 ) {
//                    b = i ;
//                }
//
//            }
//
//        }
//
//        if (a == -1 && b == -1 ) {
//            return true;
//        }
//
//        char temp[] = s.toCharArray();
//
//        char x = temp[a];
//        temp[a] = temp[b];
//        temp[b] = x ;
//
//        String last =(String) temp.toString();
//
//        return last.equals(goal) ;
//    }
//    


        //     boolean ans = false ;
//
//        HashSet<String> hs = new HashSet<>();
//
//        for (int i = 0 ; i < s.length() ; i ++){
//
//            char chr[] = s.toCharArray();
//
//            for (int j = i+1; j < s.length()-1; j++) {
//                char c = chr[i];
//                chr[i] = chr[j];
//                chr[j] = c ;
//
//            }
//
//            String temp = chr.toString();
//            hs.add(temp);
//
//        }
//        if (hs.contains(goal)){
//            ans = true ;
//        }
        // return  ans ;
//    }


        for (int i = 0; i < s.length(); i++) {
            
        }
        
        
        return true;

    }

    public static void main(String[] args) {

    }
}
