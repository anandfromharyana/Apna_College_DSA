package leet.weleet;

public class Le2255prefixes {
    public static int countPrefixes(String[] words, String s) {

        int ans = 0 ;
        for (int i =  0 ; i <words.length;i++){
            int x = words[i].length();

            if (x<=s.length()   && s.substring(0,x).equals(words[i])){
                ans++;
            }

        }
        return ans;
    }
    public static void main(String[] args) {

       String words[] = {"a", "b", "c", "ab", "bc", "abc"}, s = "abc";

    }
}
