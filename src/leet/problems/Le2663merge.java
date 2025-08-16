package leet.problems;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Le2663merge {
    public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        Map<Integer,Integer> tm = new TreeMap<>();
        List<List<Integer>> ret = new ArrayList<>();

        for(int i = 0 ; i < items1.length ; i++){

            int v = items1[i][0];
            int w = items1[i][1];

            if(tm.containsKey(v)){
                tm.put(v,tm.get(v)+w);
            }else {
                tm.put(v,w);
            }
        }


        for(int i = 0 ; i < items2.length ; i++){

            int v = items2[i][0];
            int w = items2[i][1];

            if(tm.containsKey(v)){
                tm.put(v,tm.get(v)+w);
            }else {
                tm.put(v,w);
            }
        }

        System.out.println(tm);


        for (Integer k : tm.keySet()){
            List<Integer> temp = new ArrayList<>();
            temp.add(k);
            temp.add(tm.get(k));

            ret.add(temp);
            System.out.println(temp);
        }

        return ret ;
    }
}
