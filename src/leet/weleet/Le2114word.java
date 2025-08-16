package leet.weleet;

public class Le2114word {

    public int mostWordsFound(String[] sentences) {
        int x = 0 ;
        for(int i = 0 ; i < sentences.length ; i++){

             int temp = 0 ;

            for(int j = 0 ; j < sentences[i].length() ; j++){

                if (sentences[i].charAt(j) == ' '){

                    temp++;
                    continue;
                }


            }
//            System.out.println(temp);
            x = Math.max(x,temp);
        }
        return x ;
    }

    public static void main(String[] args) {

    }
}
