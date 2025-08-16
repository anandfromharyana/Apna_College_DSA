package leet.weleet;

public class Le1957fancy {

    public static String makeFancyString(String s) {
        int len = s.length();
    StringBuilder x = new StringBuilder(s);
    StringBuilder ss = new StringBuilder();
    char ch[] = new char[len];

//        ch = s.toCharArray();
    for (int i = 0 ; i <len  ;i++ ) {
        ch[i] = s.charAt(i);
    }

    for (int i = 0 ; i <len-2;i++){
        char a = ch[i];
        char b = ch[i+1];
        char c = ch[i+2];
        if (  a==b  && a==c   )  {
           continue;
        }ss.append(a);
    }


//
//    int count = 0 ;
//    int i = 0 ;
//
//    while (i < x.length()-2){
//        count++;
//        System.out.println(count);
//
//        char a = x.charAt(i);
//        char b = x.charAt(i+1);
//        char c = x.charAt(i+2);
//        if (a == b && b == c ){
//            x.deleteCharAt(i);
//            i--;
//        }
//
//        i++;
//    }


    return ss.toString();
}
    public static void main(String[] args) {
      String  s = "aaabaaaa" ;
        System.out.println(makeFancyString(s));
    }
}

// for(int i = 0 ; i < s.length()-3 ; i++){
//        char a = s.charAt(i);
//        char b = s.charAt(i+1);
//        char c  = s.charAt(i+2);
//
//        if(a == b && b == c && c == a  ){
//            continue ;
//        }
//        x.append(a);
//
//
//    }
//    x.append(s.charAt(s.length()-3));
//    x.append(s.charAt(s.length()-2));
//
//
//        x.append(s.charAt(s.length()-1));