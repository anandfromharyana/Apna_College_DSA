package leet.weleet;

public class Le1945 {

        public static int getLucky(String s, int k) {
            StringBuilder str = new StringBuilder();

            for (int i = 0 ; i < s.length() ; i++){
                char ch = s.charAt(i) ;
                int x = (int)  ch - 96 ;
                 str.append(x);
            }

            int sum = 0 ;
            for (int i = 1 ; i <= k ; i++){
                for (int j = 0 ; j < str.length() ; j++){
                    sum = sum + str.charAt(j) - 48 ;
                }
                str.setLength(0);
                str.append(sum);
                sum = 0 ;
            }

            int total = Integer.parseInt(str.toString());

            return total  ;
          }

    public static void main(String[] args) {

        String s = "leetcode";
        int v = 2 ;
        int x = getLucky(s,v);
        System.out.println(x);
    }
}
