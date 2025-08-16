package leet.weleet;

public class Le1961prefixarraycheck {

    public static boolean isPrefixString(String s, String[] words) {


                String match = "";
                int l = words[0].length() ;
                for (int i = 0 ; i < words.length;i++){

                    l = l + words[i].length();
                    match = match+words[i];


                    System.out.println(l);
                    if (l<=s.length()){
                        String emp = s.substring(0,l-1);
                        if(!emp.equals(match)){
                            return false ;
                        }
                        System.out.println(emp);
                    }


                    System.out.println(match);

                }

                return true ;

    }

    public static void main(String[] args) {
       String s = "iloveleetcode", words[] = {"i", "love", "leetcode", "apples"};
        System.out.println(isPrefixString(s,words));

    }
}
