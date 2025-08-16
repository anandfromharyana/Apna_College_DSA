package leet.weleet;

public class Le1967apperas {

    public  static int numOfStrings(String[] patterns, String word) {

         int ans = 0 ;
        for(int i = 0 ; i < patterns.length;i++){

            if (word.contains(patterns[i])){
                ans++;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
       String  patterns[] = {"a", "abc", "bc", "d"}, word = "abc" ;
        System.out.println(numOfStrings(patterns,word));
    }
}
