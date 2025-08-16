package leet.weleet;

import java.util.List;

public class Le1773rule {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {

        int sum = 0 ;
        int j ;

        if (ruleKey.equals("type")){
            j = 0;
        } else if (ruleKey.equals("color")) {
            j = 1 ;
        }else {
            j = 2 ;
        }

        for (int i = 0 ; i < items.size();i++){


                if (items.get(i).get(j).equals(ruleValue)){
                    sum++;
                }

        }

        return sum;
    }


    public static void main(String[] args) {

    }
}
