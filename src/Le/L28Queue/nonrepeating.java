package Le.L28Queue;

import java.util.LinkedList;
import java.util.Queue;

// first non reapeating letter in a stream of charactres
public class nonrepeating {

    public static void nonreapeat(String str){
        int Freq[] = new int [26];
        Queue<Character> q = new LinkedList<>();

        for (int i = 0 ; i < str.length(); i++){
            char ch = str.charAt(i);
            q.add(ch);
            Freq[ch-'a']++ ;

        while ( !q.isEmpty() &&  Freq[q.peek()-'a'] >1){
            q.remove();

        }

        if (q.isEmpty()){
            System.out.print(-1+" ");
        }else {
            System.out.print(q.peek()+" ");
        }
    }
    }
    public static void main(String[] args) {
        String str = "abccbax";
        nonreapeat(str);

    }

}
