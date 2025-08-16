package leet.weleet;

import java.util.ArrayList;

public class Le925overtyped {

    public static boolean isLongPressedName(String name, String typed) {

        int nl = name.length();
        int tl = typed.length();
        if (name.charAt(nl-1) != typed.charAt(tl-1) || name.charAt(0) != typed.charAt(0)){
            return false ;
        }

        int i = 0 ;
        int j = 0 ;

        while (j<tl){
            if (name.charAt(i) == typed.charAt(j)){
                i++;
                j++;
            } else if (j >0 && typed.charAt(j) == typed.charAt(j-1)) {
                j++;
            }else {
                return false;
            }
        }

       return  i==name.length()-1;
    }
    public static void main(String[] args) {
        String  name = "aleex", typed = "aaleex" ;
        System.out.println(isLongPressedName(name,typed));
    }
}


////
//StringBuilder ttr = new StringBuilder(typed);
////        StringBuilder str = new StringBuilder(name);
//
//        for (int i = 0 ; i < typed.length();i++){
//char cc = typed.charAt(i);
//            if (!name.contains(cc+"")){
//        return false;
//        }
//        }
//
//int i = 0 ;
//
//
//
//        for (int j = 0 ; j <name.length() ; j++){
//char ch = name.charAt(j);
//            System.out.println(ttr+""+j+"   "+ch);
//
//            if(ttr.toString().contains(ch+"")){
//int x = ttr.indexOf( ch + "");
//                ttr.deleteCharAt(x);
//i++;
//        }else {
//        return false;
//        }
//        }
//
////        System.out.println(i);
////        System.out.println(ttr);
//        return true ;

//        while (fast < tl && slow<nl){
//
//            if (name.charAt(slow) == typed.charAt(fast)){
//                fast++;
//            }else {
//                slow++;
//            }
//
//            counter++;
//            System.out.println(counter);
//
//        }



// crr.add(name.charAt(i));
//
//             int count = 0 ;
//           char temp =  name.charAt(i);
//             while (name.charAt(j) == temp && j <nl-1){
//                 j++;
//                 count++;
//             }
//             arr.add(count);

// ArrayList<Character>  crr = new ArrayList<>();
//        ArrayList<Integer> arr = new ArrayList<>();
//        ArrayList<Integer> nrr = new ArrayList<>();
//
//        {
//            int j = 0;
//            for (int i = 0; i <= nl-2; i++) {
//                char temp = name.charAt(i);
//                crr.add(temp);
//                int count = 1 ;
//                while (temp == name.charAt(i + 1) && i < nl - 2) {
//                    i++;
//                    count++;
//                }
//                arr.add(count);
//                if (i == nl-1){
//                    if (name.charAt(nl - 1) == name.charAt(nl - 1)) {
//                        crr.add(name.charAt(nl - 1));
//                    }
//                }
//            }
//
//        }
//
//
//        System.out.println(crr.toString());
//        System.out.println(arr.toString());